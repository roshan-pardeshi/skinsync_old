package com.example.skinsync;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class AITipsActivity extends AppCompatActivity {

    TextView tvTips;
    Button btnGenerateTips;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ai_tips);

        tvTips = findViewById(R.id.tvTips);
        btnGenerateTips = findViewById(R.id.btnGenerateTips);

        btnGenerateTips.setOnClickListener(v -> {

            String[] tips = {

                    "✔ Drink More Water 💧",
                    "✔ Use Sunscreen Daily ☀️",
                    "✔ Sleep At Least 8 Hours 😴",
                    "✔ Wash Face Twice Daily 🧼",
                    "✔ Avoid Touching Your Face 🙅",
                    "✔ Eat Healthy Fruits 🍎",
                    "✔ Use Moisturizer Daily 🌿"

            };

            int random =
                    (int) (Math.random() * tips.length);

            tvTips.setText(tips[random]);

        });
    }
}