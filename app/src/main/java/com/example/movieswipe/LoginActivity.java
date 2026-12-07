package com.example.movieswipe;

import android.os.Bundle;
import android.util.Patterns;
import android.content.Intent;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class LoginActivity extends AppCompatActivity {

    private EditText emailInput;
    private EditText passwordInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        emailInput = findViewById(R.id.loginEmailInput);
        passwordInput = findViewById(R.id.loginPasswordInput);

        AppCompatButton loginButton =
                findViewById(R.id.loginButton);

        TextView goToSignupText =
                findViewById(R.id.goToSignupText);

        loginButton.setOnClickListener(v -> {

            if (validateFields()) {

                Toast.makeText(
                        LoginActivity.this,
                        "Login form is ready! Authentication will be connected next.",
                        Toast.LENGTH_LONG
                ).show();

            }
        });

        goToSignupText.setOnClickListener(v -> {

            Intent intent = new Intent(
                    LoginActivity.this,
                    SignupActivity.class
            );

            startActivity(intent);
            finish();

        });
    }

    private boolean validateFields() {

        String email = emailInput.getText().toString().trim();
        String password = passwordInput.getText().toString();

        if (email.isEmpty()) {

            emailInput.setError("Enter your email");
            emailInput.requestFocus();
            return false;

        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {

            emailInput.setError("Enter a valid email address");
            emailInput.requestFocus();
            return false;

        }

        if (password.isEmpty()) {

            passwordInput.setError("Enter your password");
            passwordInput.requestFocus();
            return false;

        }

        if (password.length() < 6) {

            passwordInput.setError(
                    "Password must contain at least 6 characters"
            );

            passwordInput.requestFocus();
            return false;

        }

        return true;
    }
}
