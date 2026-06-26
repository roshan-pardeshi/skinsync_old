package com.example.skinsync;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SkinProblemActivity extends AppCompatActivity {

    Button acneBtn, darkSpotBtn, dryBtn;
    TextView skinTypeTv;

    String selectedSkinType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_skin_problem);

        // XML connect
        acneBtn = findViewById(R.id.btnAcne);
        darkSpotBtn = findViewById(R.id.btnDarkSpot);
        dryBtn = findViewById(R.id.btnDryness);
        skinTypeTv = findViewById(R.id.tvSkinType);

        // Get skin type from previous screen
        selectedSkinType = getIntent().getStringExtra("skinType");
        skinTypeTv.setText("Skin Type: " + selectedSkinType);

        acneBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openRoutine("Acne");
            }
        });

        darkSpotBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openRoutine("Dark Spots");
            }
        });

        dryBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openRoutine("Dryness");
            }
        });
    }

    private void openRoutine(String problem) {
        Toast.makeText(this,
                selectedSkinType + " | " + problem,
                Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(SkinProblemActivity.this,
                RoutineActivity.class);
        intent.putExtra("skinType", selectedSkinType);
        intent.putExtra("problem", problem);
        startActivity(intent);
    }
}
