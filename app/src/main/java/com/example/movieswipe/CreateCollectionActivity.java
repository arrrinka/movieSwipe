package com.example.movieswipe;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CreateCollectionActivity extends AppCompatActivity {

    private EditText collectionNameInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_collection);

        collectionNameInput = findViewById(R.id.collectionNameInput);

        // Back button
        findViewById(R.id.backButton).setOnClickListener(v ->
                finish());

        // Cancel button
        findViewById(R.id.cancelButton).setOnClickListener(v ->
                finish());

        // Create button
        findViewById(R.id.createButton).setOnClickListener(v -> {
            String collectionName =
                    collectionNameInput.getText().toString().trim();

            if (collectionName.isEmpty()) {
                collectionNameInput.setError("Enter collection name");
                return;
            }

            Toast.makeText(
                    this,
                    "Saving will be connected later",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}
