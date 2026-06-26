package com.example.skinsync;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SummaryActivity extends AppCompatActivity {

    TextView tvSummary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        tvSummary = findViewById(R.id.tvSummary);

        String skinType = getIntent().getStringExtra("skinType");
        String problem = getIntent().getStringExtra("problem");
        String products = getIntent().getStringExtra("products");

        String summaryText =
                "🧾 SKIN CARE SUMMARY\n\n" +
                        "Skin Type: " + skinType + "\n" +
                        "Skin Problem: " + problem + "\n\n" +
                        "🧴 Recommended Products:\n\n" +
                        products;

        tvSummary.setText(summaryText);
    }
}
