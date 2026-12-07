
package com.example.movieswipe;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class AuthActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);

        AppCompatButton signUpButton =
                findViewById(R.id.signUpButton);

        AppCompatButton logInButton =
                findViewById(R.id.logInButton);

        signUpButton.setOnClickListener(v -> {
            Intent intent = new Intent(
                    AuthActivity.this,
                    SignupActivity.class
            );
            startActivity(intent);
        });

        logInButton.setOnClickListener(v -> {
            Intent intent = new Intent(
                    AuthActivity.this,
                    LoginActivity.class
            );
            startActivity(intent);
        });
    }
}
