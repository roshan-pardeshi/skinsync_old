package com.example.skinsync;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class RoutineActivity extends AppCompatActivity {

    TextView tvTitle, tvMorning, tvNight;
    Button btnViewProducts;

    String skinType, problem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_routine);

        // Bind Views
        tvTitle = findViewById(R.id.tvTitle);
        tvMorning = findViewById(R.id.tvMorning);
        tvNight = findViewById(R.id.tvNight);

        btnViewProducts = findViewById(R.id.btnViewProducts);

        // Get Data From Intent
        skinType = getIntent().getStringExtra("skinType");
        problem = getIntent().getStringExtra("problem");

        // Prevent Crash
        if (skinType == null) {
            skinType = "Normal Skin";
        }

        if (problem == null) {
            problem = "General Care";
        }

        // Set Title
        tvTitle.setText(
                skinType + " | " + problem
        );

        // Show Routine
        showRoutine(skinType, problem);

        // Product Screen
        btnViewProducts.setOnClickListener(v -> {

            Intent intent = new Intent(
                    RoutineActivity.this,
                    ProductActivity.class
            );

            intent.putExtra("skinType", skinType);
            intent.putExtra("problem", problem);

            startActivity(intent);

        });
    }

    private void showRoutine(String skinType, String problem) {

        String morning = "";
        String night = "";

        // OILY SKIN + ACNE
        if (skinType.equals("Oily Skin")
                && problem.equals("Acne")) {

            morning =
                    "1. Salicylic Face Wash\n" +
                            "2. Oil-Free Moisturizer\n" +
                            "3. Gel Sunscreen";

            night =
                    "1. Deep Cleanser\n" +
                            "2. Acne Control Serum\n" +
                            "3. Light Gel Moisturizer";
        }

        // DRY SKIN + ACNE
        else if (skinType.equals("Dry Skin")
                && problem.equals("Acne")) {

            morning =
                    "1. Gentle Hydrating Cleanser\n" +
                            "2. Cream Moisturizer\n" +
                            "3. SPF 50 Sunscreen";

            night =
                    "1. Mild Face Wash\n" +
                            "2. Acne Cream\n" +
                            "3. Thick Moisturizer";
        }

        // OILY + DARK SPOTS
        else if (skinType.equals("Oily Skin")
                && problem.equals("Dark Spots")) {

            morning =
                    "1. Foaming Cleanser\n" +
                            "2. Vitamin C Serum\n" +
                            "3. Matte Sunscreen";

            night =
                    "1. Cleanser\n" +
                            "2. Niacinamide Serum\n" +
                            "3. Oil-Free Moisturizer";
        }

        // DRY + DARK SPOTS
        else if (skinType.equals("Dry Skin")
                && problem.equals("Dark Spots")) {

            morning =
                    "1. Hydrating Face Wash\n" +
                            "2. Vitamin C Cream\n" +
                            "3. Moisturizing Sunscreen";

            night =
                    "1. Gentle Cleanser\n" +
                            "2. Dark Spot Cream\n" +
                            "3. Night Cream";
        }

        // COMBINATION + DRYNESS
        else if (skinType.equals("Combination Skin")
                && problem.equals("Dryness")) {

            morning =
                    "1. Mild Cleanser\n" +
                            "2. Lightweight Moisturizer\n" +
                            "3. Sunscreen";

            night =
                    "1. Hydrating Wash\n" +
                            "2. Hyaluronic Serum\n" +
                            "3. Moisturizer";
        }

        // DEFAULT ROUTINE
        else {

            morning =
                    "1. Gentle Cleanser\n" +
                            "2. Moisturizer\n" +
                            "3. Sunscreen";

            night =
                    "1. Face Wash\n" +
                            "2. Night Cream\n" +
                            "3. Hydration";
        }

        // Set Morning Routine
        tvMorning.setText(
                "🌞 Morning Routine\n\n" + morning
        );

        // Set Night Routine
        tvNight.setText(
                "🌙 Night Routine\n\n" + night
        );
    }
}