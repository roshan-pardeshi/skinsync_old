package com.example.skinsync;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        /*
         * This activity works as a launcher / splash redirect
         * User will be redirected to LoginActivity directly
         */

        Intent intent = new Intent(MainActivity.this, LoginActivity.class);
        startActivity(intent);

        // Finish MainActivity so user can't come back using back button
        finish();
    }
}
