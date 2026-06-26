package com.example.skinsync;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    TextView welcomeText;

    Button skinTypeBtn,
            logoutBtn,
            progressBtn,
            aiAnalysisBtn,
            skinProfileBtn,
            homeRemediesBtn,
            skinScoreBtn,
            comparisonBtn,
            waterReminderBtn,
            routineBtn,
            aiTipsBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // XML Connect
        welcomeText = findViewById(R.id.tvWelcome);

        skinTypeBtn = findViewById(R.id.btnSkinType);
        logoutBtn = findViewById(R.id.btnLogout);
        progressBtn = findViewById(R.id.btnProgress);

        // AI Analysis Button
        aiAnalysisBtn = findViewById(R.id.btnAIAnalysis);

        // Skin Profile Button
        skinProfileBtn = findViewById(R.id.btnSkinProfile);

        // Home Remedies Button
        homeRemediesBtn = findViewById(R.id.btnHomeRemedies);

        // Skin Score Button
        skinScoreBtn = findViewById(R.id.btnSkinScore);

        // Comparison Button
        comparisonBtn = findViewById(R.id.btnComparison);

        // Water Reminder Button
        waterReminderBtn = findViewById(R.id.btnWaterReminder);

        // Daily Routine Button
        routineBtn = findViewById(R.id.btnRoutine);

        // NEW AI Tips Button
        aiTipsBtn = findViewById(R.id.btnAITips);

        welcomeText.setText("Welcome to Skin Sync ✨");

        // Skin Type Button
        skinTypeBtn.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DashboardActivity.this,
                    SkinTypeActivity.class
            );

            startActivity(intent);

        });

        // Progress Button
        progressBtn.setOnClickListener(v -> {

            Toast.makeText(
                    DashboardActivity.this,
                    "Opening Progress...",
                    Toast.LENGTH_SHORT
            ).show();

            Intent intent = new Intent(
                    DashboardActivity.this,
                    ProgressActivity.class
            );

            startActivity(intent);

        });

        // AI Skin Analysis Button
        aiAnalysisBtn.setOnClickListener(v -> {

            Toast.makeText(
                    DashboardActivity.this,
                    "Opening AI Analysis...",
                    Toast.LENGTH_SHORT
            ).show();

            Intent intent = new Intent(
                    DashboardActivity.this,
                    SkinAnalysisActivity.class
            );

            startActivity(intent);

        });

        // Skin Profile Button
        skinProfileBtn.setOnClickListener(v -> {

            Toast.makeText(
                    DashboardActivity.this,
                    "Opening Skin Profile...",
                    Toast.LENGTH_SHORT
            ).show();

            Intent intent = new Intent(
                    DashboardActivity.this,
                    SkinProfileActivity.class
            );

            startActivity(intent);

        });

        // Home Remedies Button
        homeRemediesBtn.setOnClickListener(v -> {

            Toast.makeText(
                    DashboardActivity.this,
                    "Opening Home Remedies...",
                    Toast.LENGTH_SHORT
            ).show();

            Intent intent = new Intent(
                    DashboardActivity.this,
                    HomeRemediesActivity.class
            );

            startActivity(intent);

        });

        // Skin Score Button
        skinScoreBtn.setOnClickListener(v -> {

            Toast.makeText(
                    DashboardActivity.this,
                    "Checking Skin Score...",
                    Toast.LENGTH_SHORT
            ).show();

            Intent intent = new Intent(
                    DashboardActivity.this,
                    SkinScoreActivity.class
            );

            startActivity(intent);

        });

        // Before / After Comparison Button
        comparisonBtn.setOnClickListener(v -> {

            Toast.makeText(
                    DashboardActivity.this,
                    "Opening Comparison...",
                    Toast.LENGTH_SHORT
            ).show();

            Intent intent = new Intent(
                    DashboardActivity.this,
                    ComparisonActivity.class
            );

            startActivity(intent);

        });

        // Water Reminder Button
        waterReminderBtn.setOnClickListener(v -> {

            Toast.makeText(
                    DashboardActivity.this,
                    "Opening Water Reminder...",
                    Toast.LENGTH_SHORT
            ).show();

            Intent intent = new Intent(
                    DashboardActivity.this,
                    WaterReminderActivity.class
            );

            startActivity(intent);

        });

        // Daily Routine Button
        routineBtn.setOnClickListener(v -> {

            Toast.makeText(
                    DashboardActivity.this,
                    "Opening Daily Routine...",
                    Toast.LENGTH_SHORT
            ).show();

            Intent intent = new Intent(
                    DashboardActivity.this,
                    RoutineActivity.class
            );

            startActivity(intent);

        });

        // AI Tips Button
        aiTipsBtn.setOnClickListener(v -> {

            Toast.makeText(
                    DashboardActivity.this,
                    "Opening AI Tips...",
                    Toast.LENGTH_SHORT
            ).show();

            Intent intent = new Intent(
                    DashboardActivity.this,
                    AITipsActivity.class
            );

            startActivity(intent);

        });

        // Logout Button
        logoutBtn.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DashboardActivity.this,
                    LoginActivity.class
            );

            startActivity(intent);

            finish();

        });
    }
}