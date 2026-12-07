package com.example.movieswipe;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

public class SettingsActivity extends AppCompatActivity {

    private SwitchCompat notificationsSwitch;
    private SwitchCompat recommendationsSwitch;

    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        preferences = getSharedPreferences(
                "MovieSwipeSettings", MODE_PRIVATE);

        notificationsSwitch = findViewById(R.id.notificationsSwitch);
        recommendationsSwitch = findViewById(R.id.recommendationsSwitch);

        boolean notificationsEnabled =
                preferences.getBoolean("notifications", true);

        boolean recommendationsEnabled =
                preferences.getBoolean("recommendations", true);

        notificationsSwitch.setChecked(notificationsEnabled);
        recommendationsSwitch.setChecked(recommendationsEnabled);

        notificationsSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            preferences.edit()
                    .putBoolean("notifications", isChecked)
                    .apply();
        });

        recommendationsSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            preferences.edit()
                    .putBoolean("recommendations", isChecked)
                    .apply();
        });

        findViewById(R.id.backButton).setOnClickListener(v -> finish());
    }
}
