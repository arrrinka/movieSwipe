package com.example.movieswipe;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class BasicFiltersActivity extends AppCompatActivity {

    private String selectedGenre = "All";
    private String selectedType = "Movie";

    private LinearLayout genreRowOne;
    private LinearLayout genreRowTwo;
    private LinearLayout typeRow;

    private final int blue = Color.rgb(8, 126, 255);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_basic_filters);

        genreRowOne = findViewById(R.id.genreRowOne);
        genreRowTwo = findViewById(R.id.genreRowTwo);
        typeRow = findViewById(R.id.typeRow);

        setupChips(genreRowOne, true);
        setupChips(genreRowTwo, true);
        setupChips(typeRow, false);

        findViewById(R.id.closeFilters).setOnClickListener(v -> finish());

        findViewById(R.id.yearFrom).setOnClickListener(v ->
                showYearMenu((TextView) v, true));

        findViewById(R.id.yearTo).setOnClickListener(v ->
                showYearMenu((TextView) v, false));

        findViewById(R.id.advancedFilter).setOnClickListener(v -> {
            TextView arrow = findViewById(R.id.advancedArrow);

            arrow.animate()
                    .rotation(arrow.getRotation() == 0 ? 180 : 0)
                    .setDuration(150)
                    .start();
        });

        findViewById(R.id.applyFilters).setOnClickListener(v -> finish());
    }

    private void setupChips(LinearLayout row, boolean isGenre) {

        for (int i = 0; i < row.getChildCount(); i++) {

            TextView chip = (TextView) row.getChildAt(i);
            String value = chip.getText().toString();

            boolean selected = isGenre
                    ? value.equals(selectedGenre)
                    : value.equals(selectedType);

            updateChip(chip, selected);

            chip.setOnClickListener(v -> {

                if (isGenre) {
                    selectedGenre = value;
                    updateGenreSelection();
                } else {
                    selectedType = value;
                    updateTypeSelection();
                }
            });
        }
    }

    private void updateGenreSelection() {
        updateRow(genreRowOne, selectedGenre);
        updateRow(genreRowTwo, selectedGenre);
    }

    private void updateTypeSelection() {
        updateRow(typeRow, selectedType);
    }

    private void updateRow(LinearLayout row, String selectedValue) {

        for (int i = 0; i < row.getChildCount(); i++) {

            TextView chip = (TextView) row.getChildAt(i);

            updateChip(
                    chip,
                    chip.getText().toString().equals(selectedValue)
            );
        }
    }

    private void updateChip(TextView chip, boolean selected) {

        GradientDrawable background = new GradientDrawable();
        background.setCornerRadius(dp(30));

        if (selected) {
            background.setColor(Color.rgb(0, 31, 82));
            background.setStroke(dp(1.5f), blue);
        } else {
            background.setColor(Color.rgb(0, 20, 61));
        }

        chip.setBackground(background);
    }

    private void showYearMenu(TextView anchor, boolean isFrom) {

        PopupMenu popup = new PopupMenu(this, anchor);
        popup.getMenu().add("Any");

        for (int year = 2026; year >= 1950; year--) {
            popup.getMenu().add(String.valueOf(year));
        }

        popup.setOnMenuItemClickListener(item -> {
            String year = item.getTitle().toString();
            anchor.setText(year + "                         ⌄");
            return true;
        });

        popup.show();
    }

    private int dp(float value) {
        return (int) (value * getResources()
                .getDisplayMetrics().density + 0.5f);
    }
}
