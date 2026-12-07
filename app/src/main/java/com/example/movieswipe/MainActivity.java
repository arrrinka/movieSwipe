package com.example.movieswipe;

import android.content.Intent;
import android.os.Bundle;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Раскрашиваем Swipe: SW — красный, IPE — синий
        TextView logoSwipe = findViewById(R.id.logoSwipe);

        SpannableString logo = new SpannableString("Swipe");

        logo.setSpan(
                new ForegroundColorSpan(Color.rgb(255, 20, 70)),
                0, 2,
                SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE
        );

        logo.setSpan(
                new ForegroundColorSpan(Color.rgb(40, 70, 255)),
                2, 5,
                SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE
        );

        logoSwipe.setText(logo);

        // Переход на экран входа и регистрации
        Button getStartedButton = findViewById(R.id.getStartedButton);

        getStartedButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AuthActivity.class);
            startActivity(intent);
        });

        // Обработка системных отступов
        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                }
        );
    }
}
