package com.example.movieswipe;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class WatchedActivity extends AppCompatActivity {

    private TextView moviesTab;
    private TextView seriesTab;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_watched);

        moviesTab = findViewById(R.id.watchedMoviesTab);
        seriesTab = findViewById(R.id.watchedSeriesTab);

        // Back button
        findViewById(R.id.backButton).setOnClickListener(v -> finish());

        // Movies / Series tabs
        moviesTab.setOnClickListener(v -> selectMovies());
        seriesTab.setOnClickListener(v -> selectSeries());

        // Bottom navigation
        findViewById(R.id.navDiscover).setOnClickListener(v ->
                startActivity(new Intent(this, DiscoverActivity.class)));

        findViewById(R.id.navSwipe).setOnClickListener(v ->
                startActivity(new Intent(this, SwipeActivity.class)));

        findViewById(R.id.navFavorites).setOnClickListener(v ->
                startActivity(new Intent(this, FavoritesActivity.class)));

        findViewById(R.id.navProfile).setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));
    }

    private void selectMovies() {
        moviesTab.setBackgroundResource(R.drawable.tab_selected_bg);
        moviesTab.setTextColor(0xFFFFFFFF);

        seriesTab.setBackgroundResource(R.drawable.tab_unselected_bg);
        seriesTab.setTextColor(0xFF7191B8);
    }

    private void selectSeries() {
        seriesTab.setBackgroundResource(R.drawable.tab_selected_bg);
        seriesTab.setTextColor(0xFFFFFFFF);

        moviesTab.setBackgroundResource(R.drawable.tab_unselected_bg);
        moviesTab.setTextColor(0xFF7191B8);
    }
}
