package com.example.skinsync;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;

public class SkinProfileActivity extends AppCompatActivity {

    EditText etName, etAddress, etMobile;
    Button btnSave;

    FirebaseFirestore db;
    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_skin_profile);

        // Firebase Initialize
        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        // Bind Views
        etName = findViewById(R.id.etName);
        etAddress = findViewById(R.id.etAddress);
        etMobile = findViewById(R.id.etMobile);

        btnSave = findViewById(R.id.btnSave);

        // Save Button
        btnSave.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String address = etAddress.getText().toString().trim();
            String mobile = etMobile.getText().toString().trim();

            // Validation
            if (name.isEmpty()) {
                etName.setError("Enter Name");
                return;
            }

            if (address.isEmpty()) {
                etAddress.setError("Enter Address");
                return;
            }

            if (mobile.isEmpty()) {
                etMobile.setError("Enter Mobile Number");
                return;
            }

            if (mobile.length() != 10) {
                etMobile.setError("Enter Valid Mobile Number");
                return;
            }

            // Current User
            FirebaseUser currentUser = auth.getCurrentUser();

            if (currentUser == null) {

                Toast.makeText(
                        SkinProfileActivity.this,
                        "User not logged in ❌",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            // User ID
            String userId = currentUser.getUid();

            // Data Map
            HashMap<String, Object> userMap = new HashMap<>();

            userMap.put("name", name);
            userMap.put("address", address);
            userMap.put("mobile", mobile);

            // Save Data
            db.collection("Users")
                    .document(userId)
                    .set(userMap)

                    .addOnSuccessListener(unused -> {

                        Toast.makeText(
                                SkinProfileActivity.this,
                                "Profile Saved Successfully ✅",
                                Toast.LENGTH_SHORT
                        ).show();

                        // Open Dashboard
                        Intent intent = new Intent(
                                SkinProfileActivity.this,
                                DashboardActivity.class
                        );

                        startActivity(intent);

                        finish();

                    })

                    .addOnFailureListener(e -> {

                        Toast.makeText(
                                SkinProfileActivity.this,
                                "Failed : " + e.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();

                    });

        });
    }
}