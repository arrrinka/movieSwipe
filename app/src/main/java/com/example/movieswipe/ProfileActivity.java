package com.example.movieswipe;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        findViewById(R.id.navDiscover).setOnClickListener(v ->
                startActivity(new Intent(this, DiscoverActivity.class)));

        findViewById(R.id.navSwipe).setOnClickListener(v ->
                startActivity(new Intent(this, SwipeActivity.class)));

        findViewById(R.id.navFavorites).setOnClickListener(v ->
                startActivity(new Intent(this, FavoritesActivity.class)));

        findViewById(R.id.editProfile).setOnClickListener(v ->
                startActivity(new Intent(this, EditProfileActivity.class)));

        findViewById(R.id.openWatched).setOnClickListener(v ->
                startActivity(new Intent(this, WatchedActivity.class)));

        findViewById(R.id.openCollections).setOnClickListener(v ->
                startActivity(new Intent(this, CollectionsActivity.class)));

        findViewById(R.id.openLanguage).setOnClickListener(v ->
                startActivity(new Intent(this, AppLanguageActivity.class)));

        findViewById(R.id.openSettings).setOnClickListener(v ->
                startActivity(new Intent(this, SettingsActivity.class)));

        findViewById(R.id.exitProfile).setOnClickListener(v ->
                showMessage("Exit profile"));
    }

    private void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
