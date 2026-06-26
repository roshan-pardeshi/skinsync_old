package com.example.skinsync;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class LoginActivity extends AppCompatActivity {

    EditText emailEt, passwordEt;
    Button loginBtn, registerBtn;

    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Firebase
        mAuth = FirebaseAuth.getInstance();

        // Bind Views
        emailEt = findViewById(R.id.etEmail);
        passwordEt = findViewById(R.id.etPassword);

        loginBtn = findViewById(R.id.btnLogin);
        registerBtn = findViewById(R.id.btnRegister);

        // Login Button
        loginBtn.setOnClickListener(v -> {

            String email = emailEt.getText().toString().trim();
            String password = passwordEt.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {

                Toast.makeText(
                        LoginActivity.this,
                        "Email ani Password tak 😅",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                mAuth.signInWithEmailAndPassword(email, password)
                        .addOnCompleteListener(task -> {

                            if (task.isSuccessful()) {

                                Toast.makeText(    //showing popup msg on the screen
                                        LoginActivity.this,
                                        "Login Successful ✅",
                                        Toast.LENGTH_SHORT
                                ).show();

                                // ADMIN LOGIN
                                if (email.equals("admin@gmail.com")) {

                                    Intent intent = new Intent(
                                            LoginActivity.this,
                                            AdminActivity.class
                                    );

                                    intent.setFlags(
                                            Intent.FLAG_ACTIVITY_NEW_TASK |
                                                    Intent.FLAG_ACTIVITY_CLEAR_TASK
                                    );

                                    startActivity(intent);

                                }

                                // NORMAL USER LOGIN
                                else {

                                    Intent intent = new Intent(
                                            LoginActivity.this,
                                            DashboardActivity.class
                                    );

                                    intent.setFlags(
                                            Intent.FLAG_ACTIVITY_NEW_TASK |
                                                    Intent.FLAG_ACTIVITY_CLEAR_TASK
                                    );

                                    startActivity(intent);

                                }

                            } else {

                                Toast.makeText(
                                        LoginActivity.this,
                                        "Login Failed ❌",
                                        Toast.LENGTH_SHORT
                                ).show();
                            }
                        });
            }
        });

        // Register Button
        registerBtn.setOnClickListener(v -> {

            Intent intent = new Intent(
                    LoginActivity.this,
                    RegisterActivity.class
            );

            startActivity(intent);

        });
    }
}