//package com.example.skinsync;
//
//import android.content.Intent;
//import android.os.Bundle;
//import android.text.TextUtils;
//import android.widget.Button;
//import android.widget.EditText;
//import android.widget.Toast;
//
//import androidx.appcompat.app.AppCompatActivity;
//
//import com.google.firebase.auth.FirebaseAuth;
//
//public class RegisterActivity extends AppCompatActivity {
//
//    EditText nameEt, emailEt, passwordEt;
//    Button registerBtn, loginBtn;
//
//    FirebaseAuth mAuth;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_register);
//
//        // Firebase initialize
//        mAuth = FirebaseAuth.getInstance();
//
//        // Bind views
//        nameEt = findViewById(R.id.etName);
//        emailEt = findViewById(R.id.etEmail);
//        passwordEt = findViewById(R.id.etPassword);
//        registerBtn = findViewById(R.id.btnRegister);
//        loginBtn = findViewById(R.id.btnLogin);
//
//        // Register button
//        registerBtn.setOnClickListener(v -> {
//
//            String name = nameEt.getText().toString().trim();
//            String email = emailEt.getText().toString().trim();
//            String password = passwordEt.getText().toString().trim();
//
//            if (TextUtils.isEmpty(name) ||
//                    TextUtils.isEmpty(email) ||
//                    TextUtils.isEmpty(password)) {
//
//                Toast.makeText(
//                        RegisterActivity.this,
//                        "Sagla info bhar bhau 😅",
//                        Toast.LENGTH_SHORT
//                ).show();
//
//            } else {
//
//                // 🔥 Firebase register
//                mAuth.createUserWithEmailAndPassword(email, password)
//                        .addOnCompleteListener(task -> {
//
//                            if (task.isSuccessful()) {
//
//                                Toast.makeText(
//                                        RegisterActivity.this,
//                                        "Register Successful ✅",
//                                        Toast.LENGTH_SHORT
//                                ).show();
//
//                                // Open Skin Profile Activity
//                                Intent intent = new Intent(
//                                        RegisterActivity.this,
//                                        SkinProfileActivity.class
//                                );
//
//                                startActivity(intent);
//                                finish();
//
//                            } else {
//
//                                Toast.makeText(
//                                        RegisterActivity.this,
//
//                                        "Register Failed ❌",
//                                        Toast.LENGTH_SHORT
//                                ).show();
//
//                            }
//
//                        });
//            }
//
//        });
//
//        // Login redirect button
//        loginBtn.setOnClickListener(v -> {
//
//            Intent intent = new Intent(
//                    RegisterActivity.this,
//                    LoginActivity.class
//            );
//
//            startActivity(intent);
//            finish();
//
//        });
//    }
//}
package com.example.skinsync;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class RegisterActivity extends AppCompatActivity {

    EditText nameEt, emailEt, passwordEt;
    Button registerBtn, loginBtn;

    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Firebase initialize
        mAuth = FirebaseAuth.getInstance();

        // Bind views
        nameEt = findViewById(R.id.etName);
        emailEt = findViewById(R.id.etEmail);
        passwordEt = findViewById(R.id.etPassword);

        registerBtn = findViewById(R.id.btnRegister);
        loginBtn = findViewById(R.id.btnLogin);

        // Register button
        registerBtn.setOnClickListener(v -> {

            String name = nameEt.getText().toString().trim();
            String email = emailEt.getText().toString().trim();
            String password = passwordEt.getText().toString().trim();

            // Validation
            if (TextUtils.isEmpty(name) ||
                    TextUtils.isEmpty(email) ||
                    TextUtils.isEmpty(password)) {

                Toast.makeText(
                        RegisterActivity.this,
                        "fill the info 😅",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                // Firebase Register
                mAuth.createUserWithEmailAndPassword(email, password)
                        .addOnCompleteListener(task -> {

                            if (task.isSuccessful()) {

                                Toast.makeText(
                                        RegisterActivity.this,
                                        "Register Successful ✅",
                                        Toast.LENGTH_SHORT
                                ).show();

                                // Open Login Activity
                                Intent intent = new Intent(
                                        RegisterActivity.this,
                                        LoginActivity.class
                                );

                                startActivity(intent);
                                finish();

                            } else {

                                Toast.makeText(
                                        RegisterActivity.this,
                                        "Register Failed ❌",
                                        Toast.LENGTH_SHORT
                                ).show();

                            }

                        });
            }

        });

        // Login button redirect
        loginBtn.setOnClickListener(v -> {

            Intent intent = new Intent(
                    RegisterActivity.this,
                    LoginActivity.class
            );

            startActivity(intent);
            finish();

        });
    }
}