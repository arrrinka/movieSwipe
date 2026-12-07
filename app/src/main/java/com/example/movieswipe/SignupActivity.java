
package com.example.movieswipe;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.UserProfileChangeRequest;

public class SignupActivity extends AppCompatActivity {

    private EditText nameInput;
    private EditText emailInput;
    private EditText passwordInput;
    private EditText confirmPasswordInput;

    private AppCompatButton createAccountButton;

    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        // Initialize Firebase Authentication
        mAuth = FirebaseAuth.getInstance();

        nameInput = findViewById(R.id.nameInput);
        emailInput = findViewById(R.id.signupEmailInput);
        passwordInput = findViewById(R.id.signupPasswordInput);
        confirmPasswordInput = findViewById(R.id.confirmPasswordInput);

        createAccountButton = findViewById(R.id.createAccountButton);

        TextView goToLoginText =
                findViewById(R.id.goToLoginText);

        createAccountButton.setOnClickListener(v -> {
            if (validateFields()) {
                registerUser();
            }
        });

        goToLoginText.setOnClickListener(v -> {
            startActivity(new Intent(
                    SignupActivity.this,
                    LoginActivity.class
            ));
            finish();
        });
    }

    private boolean validateFields() {

        String name = nameInput.getText().toString().trim();
        String email = emailInput.getText().toString().trim();
        String password = passwordInput.getText().toString();
        String confirmPassword =
                confirmPasswordInput.getText().toString();

        if (name.isEmpty()) {
            nameInput.setError("Enter your name");
            nameInput.requestFocus();
            return false;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailInput.setError("Enter a valid email");
            emailInput.requestFocus();
            return false;
        }

        if (password.length() < 6) {
            passwordInput.setError(
                    "Password must contain at least 6 characters"
            );
            passwordInput.requestFocus();
            return false;
        }

        if (!password.equals(confirmPassword)) {
            confirmPasswordInput.setError(
                    "Passwords do not match"
            );
            confirmPasswordInput.requestFocus();
            return false;
        }

        return true;
    }

    private void registerUser() {

        String name = nameInput.getText().toString().trim();
        String email = emailInput.getText().toString().trim();
        String password = passwordInput.getText().toString();

        createAccountButton.setEnabled(false);
        createAccountButton.setText("Creating account...");

        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {

                    if (task.isSuccessful()) {

                        // Save user's name in Firebase profile
                        UserProfileChangeRequest profileUpdates =
                                new UserProfileChangeRequest.Builder()
                                        .setDisplayName(name)
                                        .build();

                        mAuth.getCurrentUser()
                                .updateProfile(profileUpdates)
                                .addOnCompleteListener(profileTask -> {

                                    if (profileTask.isSuccessful()) {

                                        Toast.makeText(
                                                SignupActivity.this,
                                                "Account created successfully!",
                                                Toast.LENGTH_LONG
                                        ).show();

                                    } else {

                                        Toast.makeText(
                                                SignupActivity.this,
                                                "Account created, but profile update failed",
                                                Toast.LENGTH_LONG
                                        ).show();
                                    }

                                    createAccountButton.setEnabled(true);
                                    createAccountButton.setText("Create account");
                                });

                    } else {

                        Toast.makeText(
                                SignupActivity.this,
                                "Registration failed: " +
                                        task.getException().getMessage(),
                                Toast.LENGTH_LONG
                        ).show();

                        createAccountButton.setEnabled(true);
                        createAccountButton.setText("Create account");
                    }
                });
    }
}
