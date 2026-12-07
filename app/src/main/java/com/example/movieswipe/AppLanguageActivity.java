package com.example.movieswipe;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AppLanguageActivity extends AppCompatActivity {

    private LinearLayout englishOption;
    private LinearLayout russianOption;

    private TextView englishCheck;
    private TextView russianCheck;

    private String selectedLanguage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_app_language);

        englishOption = findViewById(R.id.englishOption);
        russianOption = findViewById(R.id.russianOption);

        englishCheck = findViewById(R.id.englishCheck);
        russianCheck = findViewById(R.id.russianCheck);

        SharedPreferences preferences =
                getSharedPreferences("MovieSwipeSettings", MODE_PRIVATE);

        selectedLanguage = preferences.getString("language", "English");

        updateSelection();

        englishOption.setOnClickListener(v -> {
            selectedLanguage = "English";
            updateSelection();
        });

        russianOption.setOnClickListener(v -> {
            selectedLanguage = "Русский";
            updateSelection();
        });

        findViewById(R.id.backButton).setOnClickListener(v -> finish());

        findViewById(R.id.applyLanguageButton).setOnClickListener(v -> {

            preferences.edit()
                    .putString("language", selectedLanguage)
                    .apply();

            Toast.makeText(this,
                    "Language preference saved",
                    Toast.LENGTH_SHORT).show();

            finish();
        });
    }

    private void updateSelection() {

        if (selectedLanguage.equals("English")) {

            englishOption.setBackgroundResource(
                    R.drawable.language_option_selected);

            russianOption.setBackgroundResource(
                    R.drawable.language_option_unselected);

            englishCheck.setText("✓");
            russianCheck.setText("");

        } else {

            englishOption.setBackgroundResource(
                    R.drawable.language_option_unselected);

            russianOption.setBackgroundResource(
                    R.drawable.language_option_selected);

            englishCheck.setText("");
            russianCheck.setText("✓");
        }
    }
}
