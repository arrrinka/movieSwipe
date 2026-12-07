package com.example.movieswipe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SwipeActivity extends AppCompatActivity {

    private FrameLayout frontCard;
    private FrameLayout backCard;

    private boolean isBackVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_swipe);

        frontCard = findViewById(R.id.swipeCardFront);
        backCard = findViewById(R.id.swipeCardBack);

        frontCard.setOnClickListener(v -> showBackCard());
        backCard.setOnClickListener(v -> showFrontCard());

        findViewById(R.id.dislikeButton).setOnClickListener(v ->
                Toast.makeText(this, "Dislike", Toast.LENGTH_SHORT).show());

        findViewById(R.id.likeButton).setOnClickListener(v ->
                Toast.makeText(this, "Added to favorites", Toast.LENGTH_SHORT).show());

        findViewById(R.id.filterButton).setOnClickListener(v ->
                startActivity(new Intent(this, BasicFiltersActivity.class)));

        // Bottom navigation
        findViewById(R.id.discoverNav).setOnClickListener(v ->
                openScreen(DiscoverActivity.class));

        findViewById(R.id.swipeNav).setOnClickListener(v -> {
            // Already on Swipe
        });

        findViewById(R.id.favoritesNav).setOnClickListener(v ->
                openScreen(FavoritesActivity.class));

        findViewById(R.id.profileNav).setOnClickListener(v ->
                openScreen(ProfileActivity.class));
    }

    private void showBackCard() {
        if (!isBackVisible) {
            frontCard.setVisibility(View.GONE);
            backCard.setVisibility(View.VISIBLE);
            isBackVisible = true;
        }
    }

    private void showFrontCard() {
        if (isBackVisible) {
            backCard.setVisibility(View.GONE);
            frontCard.setVisibility(View.VISIBLE);
            isBackVisible = false;
        }
    }

    private void openScreen(Class<?> screen) {
        startActivity(new Intent(this, screen));
    }
}
