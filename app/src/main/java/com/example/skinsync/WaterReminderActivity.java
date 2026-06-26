package com.example.skinsync;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;

public class WaterReminderActivity extends AppCompatActivity {

    Button btnNotify;

    String CHANNEL_ID = "water_reminder";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_water_reminder);

        btnNotify = findViewById(R.id.btnNotify);

        createNotificationChannel();

        // Ask Notification Permission
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.POST_NOTIFICATIONS},
                    101
            );
        }

        btnNotify.setOnClickListener(v -> {

            // Random Messages
            String[] messages = {

                    "Keep Your Skin Hydrated 😎",
                    "Healthy Skin Starts With Water 💧",
                    "Drink Water For Glowing Skin ✨",
                    "Hydrated Skin Is Happy Skin 🌿",
                    "Stay Fresh And Drink Water 😍"

            };

            int random =
                    (int) (Math.random() * messages.length);

            String randomMessage = messages[random];

            NotificationCompat.Builder builder =
                    new NotificationCompat.Builder(
                            WaterReminderActivity.this,
                            CHANNEL_ID
                    )

                            .setSmallIcon(R.mipmap.ic_launcher)
                            .setContentTitle("Drink Water 💧")
                            .setContentText(randomMessage)
                            .setPriority(NotificationCompat.PRIORITY_HIGH);

            NotificationManager manager =
                    (NotificationManager) getSystemService(NOTIFICATION_SERVICE);

            // Permission Check
            if (ActivityCompat.checkSelfPermission(
                    WaterReminderActivity.this,
                    Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {

                Toast.makeText(
                        WaterReminderActivity.this,
                        "Notification Permission Denied",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            manager.notify(1, builder.build());

            Toast.makeText(
                    WaterReminderActivity.this,
                    "Notification Sent 💧",
                    Toast.LENGTH_SHORT
            ).show();

        });
    }

    private void createNotificationChannel() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            NotificationChannel channel =
                    new NotificationChannel(
                            CHANNEL_ID,
                            "Water Reminder",
                            NotificationManager.IMPORTANCE_HIGH
                    );

            NotificationManager manager =
                    getSystemService(NotificationManager.class);

            manager.createNotificationChannel(channel);
        }
    }
}