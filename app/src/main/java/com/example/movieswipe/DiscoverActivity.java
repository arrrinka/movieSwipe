package com.example.movieswipe;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DiscoverActivity extends AppCompatActivity {

    private TextView moviesTab;
    private TextView seriesTab;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_discover);

        moviesTab = findViewById(R.id.moviesTab);
        seriesTab = findViewById(R.id.seriesTab);

        moviesTab.setOnClickListener(v -> selectTab(true));
        seriesTab.setOnClickListener(v -> selectTab(false));

        // Bottom navigation
        findViewById(R.id.discoverNav).setOnClickListener(v -> {
            // Already on Discover
        });

        findViewById(R.id.swipeNav).setOnClickListener(v ->
                openScreen(SwipeActivity.class));

        findViewById(R.id.favoritesNav).setOnClickListener(v ->
                openScreen(FavoritesActivity.class));

        findViewById(R.id.profileNav).setOnClickListener(v ->
                openScreen(ProfileActivity.class));
    }

    private void selectTab(boolean moviesSelected) {

        if (moviesSelected) {
            moviesTab.setBackgroundResource(R.drawable.tab_selected_bg);
            seriesTab.setBackgroundResource(R.drawable.tab_unselected_bg);

            moviesTab.setTextColor(0xFFFFFFFF);
            seriesTab.setTextColor(0xFF82A8D1);

        } else {
            seriesTab.setBackgroundResource(R.drawable.tab_selected_bg);
            moviesTab.setBackgroundResource(R.drawable.tab_unselected_bg);

            seriesTab.setTextColor(0xFFFFFFFF);
            moviesTab.setTextColor(0xFF82A8D1);
        }
    }

    private void openScreen(Class<?> screen) {
        startActivity(new Intent(this, screen));
    }
}
