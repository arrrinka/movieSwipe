package com.example.movieswipe;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CollectionDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_collection_details);

        String collectionName = getIntent().getStringExtra("collection_name");

        if (collectionName == null || collectionName.trim().isEmpty()) {
            collectionName = "Collection";
        }

        TextView title = findViewById(R.id.collectionTitle);
        title.setText(collectionName);

        findViewById(R.id.backButton).setOnClickListener(v ->
                finish());

        findViewById(R.id.addMoviesButton).setOnClickListener(v ->
                Toast.makeText(this,
                        "Movie selection will be added later",
                        Toast.LENGTH_SHORT).show());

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
}
