package com.example.skinsync;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProductActivity extends AppCompatActivity {

    TextView tvTitle, tvCleanser, tvMoisturizer,
            tvSerum, tvSunscreen;

    Button btnSummary, btnTips;

    String skinType, problem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product);

        // XML Bind
        tvTitle = findViewById(R.id.tvTitle);

        tvCleanser = findViewById(R.id.tvCleanser);
        tvMoisturizer = findViewById(R.id.tvMoisturizer);
        tvSerum = findViewById(R.id.tvSerum);
        tvSunscreen = findViewById(R.id.tvSunscreen);

        btnSummary = findViewById(R.id.btnSummary);
        btnTips = findViewById(R.id.btnTips);

        // Get Intent Data
        skinType = getIntent().getStringExtra("skinType");
        problem = getIntent().getStringExtra("problem");

        tvTitle.setText(
                skinType + " | " + problem + " Products"
        );

        // Show Dynamic Products
        showProducts(skinType, problem);

        // SUMMARY BUTTON
        btnSummary.setOnClickListener(v -> {

            String products =
                    tvCleanser.getText().toString() + "\n\n" +
                            tvMoisturizer.getText().toString() + "\n\n" +
                            tvSerum.getText().toString() + "\n\n" +
                            tvSunscreen.getText().toString();

            Intent summaryIntent = new Intent(
                    ProductActivity.this,
                    SummaryActivity.class
            );

            summaryIntent.putExtra("skinType", skinType);
            summaryIntent.putExtra("problem", problem);
            summaryIntent.putExtra("products", products);

            startActivity(summaryIntent);
        });

        // WEEKLY TIPS BUTTON
        btnTips.setOnClickListener(v -> {

            Intent tipsIntent = new Intent(
                    ProductActivity.this,
                    WeeklyTipsActivity.class
            );

            tipsIntent.putExtra("skinType", skinType);
            tipsIntent.putExtra("problem", problem);

            startActivity(tipsIntent);

        });
    }

    private void showProducts(String skinType,
                              String problem) {

        // OILY + ACNE
        if (skinType.equals("Oily Skin")
                && problem.equals("Acne")) {

            tvCleanser.setText(
                    "🧼 Cleanser\n" +
                            "Salicylic Acid Face Wash"
            );

            tvMoisturizer.setText(
                    "💧 Moisturizer\n" +
                            "Oil-Free Gel Moisturizer"
            );

            tvSerum.setText(
                    "🧪 Serum\n" +
                            "Niacinamide Serum"
            );

            tvSunscreen.setText(
                    "☀️ Sunscreen\n" +
                            "Matte SPF 50 Sunscreen"
            );
        }

        // DRY + ACNE
        else if (skinType.equals("Dry Skin")
                && problem.equals("Acne")) {

            tvCleanser.setText(
                    "🧼 Cleanser\n" +
                            "Hydrating Gentle Cleanser"
            );

            tvMoisturizer.setText(
                    "💧 Moisturizer\n" +
                            "Ceramide Moisturizer"
            );

            tvSerum.setText(
                    "🧪 Serum\n" +
                            "Hydrating Acne Serum"
            );

            tvSunscreen.setText(
                    "☀️ Sunscreen\n" +
                            "Moisturizing SPF 50"
            );
        }

        // OILY + DARK SPOTS
        else if (skinType.equals("Oily Skin")
                && problem.equals("Dark Spots")) {

            tvCleanser.setText(
                    "🧼 Cleanser\n" +
                            "Brightening Foaming Wash"
            );

            tvMoisturizer.setText(
                    "💧 Moisturizer\n" +
                            "Light Gel Moisturizer"
            );

            tvSerum.setText(
                    "🧪 Serum\n" +
                            "Vitamin C Serum"
            );

            tvSunscreen.setText(
                    "☀️ Sunscreen\n" +
                            "Oil-Free SPF 50"
            );
        }

        // DRY + DARK SPOTS
        else if (skinType.equals("Dry Skin")
                && problem.equals("Dark Spots")) {

            tvCleanser.setText(
                    "🧼 Cleanser\n" +
                            "Creamy Hydrating Cleanser"
            );

            tvMoisturizer.setText(
                    "💧 Moisturizer\n" +
                            "Deep Nourishing Cream"
            );

            tvSerum.setText(
                    "🧪 Serum\n" +
                            "Vitamin C Brightening Serum"
            );

            tvSunscreen.setText(
                    "☀️ Sunscreen\n" +
                            "Hydrating SPF 50"
            );
        }

        // COMBINATION + DRYNESS
        else if (skinType.equals("Combination Skin")
                && problem.equals("Dryness")) {

            tvCleanser.setText(
                    "🧼 Cleanser\n" +
                            "Balanced Hydrating Cleanser"
            );

            tvMoisturizer.setText(
                    "💧 Moisturizer\n" +
                            "Lightweight Moisturizer"
            );

            tvSerum.setText(
                    "🧪 Serum\n" +
                            "Hyaluronic Acid Serum"
            );

            tvSunscreen.setText(
                    "☀️ Sunscreen\n" +
                            "SPF 30 Daily Sunscreen"
            );
        }

        // DEFAULT
        else {

            tvCleanser.setText(
                    "🧼 Cleanser\n" +
                            "Gentle Face Wash"
            );

            tvMoisturizer.setText(
                    "💧 Moisturizer\n" +
                            "Daily Moisturizer"
            );

            tvSerum.setText(
                    "🧪 Serum\n" +
                            "Vitamin Serum"
            );

            tvSunscreen.setText(
                    "☀️ Sunscreen\n" +
                            "SPF 30 Sunscreen"
            );
        }
    }
}