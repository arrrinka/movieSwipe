package com.example.movieswipe;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EditProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        EditText nameInput = findViewById(R.id.profileNameInput);
        EditText emailInput = findViewById(R.id.profileEmailInput);

        findViewById(R.id.backButton).setOnClickListener(v -> {
            finish();
        });

        findViewById(R.id.cancelButton).setOnClickListener(v -> {
            finish();
        });

        findViewById(R.id.saveProfileButton).setOnClickListener(v -> {

            String name = nameInput.getText().toString().trim();
            String email = emailInput.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty()) {

                Toast.makeText(this,
                        "Please fill in all fields",
                        Toast.LENGTH_SHORT).show();

            } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {

                Toast.makeText(this,
                        "Please enter a valid email",
                        Toast.LENGTH_SHORT).show();

            } else {

                Toast.makeText(this,
                        "Profile saving will be connected later",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
