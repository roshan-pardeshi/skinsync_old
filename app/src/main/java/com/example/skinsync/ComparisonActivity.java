package com.example.skinsync;

import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class ComparisonActivity extends AppCompatActivity {

    ImageView imgBefore, imgAfter;
    Button btnBefore, btnAfter;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_comparison);

        imgBefore = findViewById(R.id.imgBefore);
        imgAfter = findViewById(R.id.imgAfter);

        btnBefore = findViewById(R.id.btnBefore);
        btnAfter = findViewById(R.id.btnAfter);

        tvResult = findViewById(R.id.tvResult);

        // Before Image Picker
        ActivityResultLauncher<String> beforePicker =
                registerForActivityResult(
                        new ActivityResultContracts.GetContent(),
                        uri -> {
                            if (uri != null) {
                                imgBefore.setImageURI(uri);
                            }
                        });

        // After Image Picker
        ActivityResultLauncher<String> afterPicker =
                registerForActivityResult(
                        new ActivityResultContracts.GetContent(),
                        uri -> {
                            if (uri != null) {

                                imgAfter.setImageURI(uri);

                                tvResult.setText(
                                        "Skin Improvement Detected 😍"
                                );
                            }
                        });

        btnBefore.setOnClickListener(v -> {
            beforePicker.launch("image/*");
        });

        btnAfter.setOnClickListener(v -> {
            afterPicker.launch("image/*");
        });
    }
}