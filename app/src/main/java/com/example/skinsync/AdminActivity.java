package com.example.skinsync;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

public class AdminActivity
        extends AppCompatActivity {

    TextView tvTotalUsers;

    FirebaseFirestore db;

    @Override
    protected void onCreate(
            Bundle savedInstanceState
    ) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_admin);

        tvTotalUsers =
                findViewById(R.id.tvTotalUsers);

        db = FirebaseFirestore.getInstance();

        // LIVE USER COUNT
        db.collection("Users")
                .addSnapshotListener(
                        (value, error) -> {

                            if (value != null) {

                                int totalUsers =
                                        value.size();

                                tvTotalUsers.setText(
                                        "Total Users : "
                                                + totalUsers
                                );
                            }
                        });
    }
}