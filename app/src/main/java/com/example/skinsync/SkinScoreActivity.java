package com.example.skinsync;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class SkinScoreActivity extends AppCompatActivity {

    ProgressBar progressBar;
    TextView tvScore, tvMessage;
    Button btnCheck;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_skin_score);

        progressBar = findViewById(R.id.progressBar);
        tvScore = findViewById(R.id.tvScore);
        tvMessage = findViewById(R.id.tvMessage);
        btnCheck = findViewById(R.id.btnCheck);

        btnCheck.setOnClickListener(v -> {

            Random random = new Random();

            int score = random.nextInt(41) + 60;

            progressBar.setProgress(score);

            tvScore.setText(score + "/100");

            if (score >= 80) {

                tvMessage.setText("Excellent Skin Health 😍");

            } else if (score >= 70) {

                tvMessage.setText("Good Skin Health 😊");

            } else {

                tvMessage.setText("Needs More Care 😐");

            }

        });
    }
}