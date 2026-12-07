package com.example.movieswipe;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CollectionsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_collections);

        // Back button
        findViewById(R.id.backButton).setOnClickListener(v ->
                finish());

        // Collection clicks
        findViewById(R.id.collectionRomcoms).setOnClickListener(v ->
                openCollection("Best romcoms"));

        findViewById(R.id.collectionFall).setOnClickListener(v ->
                openCollection("Fall movie list"));

        findViewById(R.id.collectionChristmas).setOnClickListener(v ->
                openCollection("Christmas vibes"));

        // Create collection
        findViewById(R.id.createCollection).setOnClickListener(v ->
                startActivity(new Intent(this, CreateCollectionActivity.class)));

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

    private void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
    private void openCollection(String collectionName) {
        Intent intent = new Intent(this, CollectionDetailsActivity.class);
        intent.putExtra("collection_name", collectionName);
        startActivity(intent);
    }
}
