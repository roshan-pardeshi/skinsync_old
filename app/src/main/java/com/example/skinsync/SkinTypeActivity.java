package com.example.skinsync;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SkinTypeActivity extends AppCompatActivity {

    Button oilyBtn, dryBtn, comboBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_skin_type);

        oilyBtn = findViewById(R.id.btnOily);
        dryBtn = findViewById(R.id.btnDry);
        comboBtn = findViewById(R.id.btnCombo);

        oilyBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openNext("Oily Skin");
            }
        });

        dryBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openNext("Dry Skin");
            }
        });

        comboBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openNext("Combination Skin");
            }
        });
    }

    private void openNext(String skinType) {
        Toast.makeText(this,
                "Selected: " + skinType,
                Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(SkinTypeActivity.this,
                SkinProblemActivity.class);
        intent.putExtra("skinType", skinType);
        startActivity(intent);
    }
}
