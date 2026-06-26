//package com.example.skinsync;
//
//import android.os.Bundle;
//
//import androidx.appcompat.app.AppCompatActivity;
//
//public class HomeRemediesActivity extends AppCompatActivity {
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_home_remedies);
//    }
//}
package com.example.skinsync;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class HomeRemediesActivity extends AppCompatActivity {

    CardView acneCard, darkSpotCard, drySkinCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_remedies);

        // Connect XML IDs
        acneCard = findViewById(R.id.acneCard);
        darkSpotCard = findViewById(R.id.darkSpotCard);
        drySkinCard = findViewById(R.id.drySkinCard);

        // First hide all cards
        acneCard.setVisibility(View.GONE);
        darkSpotCard.setVisibility(View.GONE);
        drySkinCard.setVisibility(View.GONE);

        // Get data from intent
        String type = getIntent().getStringExtra("TYPE");

        // Show only selected remedy
        if (type != null) {

            if (type.equals("acne")) {
                acneCard.setVisibility(View.VISIBLE);

            } else if (type.equals("darkspots")) {
                darkSpotCard.setVisibility(View.VISIBLE);

            } else if (type.equals("dryskin")) {
                drySkinCard.setVisibility(View.VISIBLE);
            }
        }
    }
}