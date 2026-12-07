package com.example.movieswipe;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class FavoritesActivity extends AppCompatActivity {

    private TextView moviesTab;
    private TextView seriesTab;

    private boolean moviesSelected = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        moviesTab = findViewById(R.id.favoritesMoviesTab);
        seriesTab = findViewById(R.id.favoritesSeriesTab);

        moviesTab.setOnClickListener(v -> {
            moviesSelected = true;
            updateTabs();
        });

        seriesTab.setOnClickListener(v -> {
            moviesSelected = false;
            updateTabs();
        });

        // Bottom navigation
        findViewById(R.id.navDiscover).setOnClickListener(v ->
                openScreen(DiscoverActivity.class));

        findViewById(R.id.navSwipe).setOnClickListener(v ->
                openScreen(SwipeActivity.class));

        findViewById(R.id.navFavorites).setOnClickListener(v -> {
            // Already on Favorites
        });

        findViewById(R.id.navProfile).setOnClickListener(v ->
                openScreen(ProfileActivity.class));
    }

    private void updateTabs() {

        if (moviesSelected) {
            moviesTab.setBackgroundResource(R.drawable.tab_selected_bg);
            moviesTab.setTextColor(0xFFFFFFFF);

            seriesTab.setBackgroundResource(R.drawable.tab_unselected_bg);
            seriesTab.setTextColor(0xFFA5B5CC);

        } else {
            seriesTab.setBackgroundResource(R.drawable.tab_selected_bg);
            seriesTab.setTextColor(0xFFFFFFFF);

            moviesTab.setBackgroundResource(R.drawable.tab_unselected_bg);
            moviesTab.setTextColor(0xFFA5B5CC);
        }
    }

    private void openScreen(Class<?> screen) {
        startActivity(new Intent(this, screen));
    }
}
