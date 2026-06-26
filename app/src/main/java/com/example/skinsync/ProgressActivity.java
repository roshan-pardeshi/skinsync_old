package com.example.skinsync;

import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProgressActivity extends AppCompatActivity {

    ProgressBar progressBar;
    TextView tvProgress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        try {

            setContentView(R.layout.activity_progress);

            progressBar = findViewById(R.id.progressBar);
            tvProgress = findViewById(R.id.tvProgress);

            int progress = 65;

            progressBar.setMax(100);
            progressBar.setProgress(progress);

            tvProgress.setText(progress + "% Improved");

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}