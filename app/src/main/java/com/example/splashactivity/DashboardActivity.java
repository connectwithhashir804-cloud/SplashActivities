package com.example.splashactivity;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;

public class DashboardActivity extends Activity {

    TextView greeting;
    Button profileButton, logoutButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        greeting = findViewById(R.id.greeting);
        profileButton = findViewById(R.id.profileButton);
        logoutButton = findViewById(R.id.logoutButton);

        String name = getSharedPreferences(
                "UserData", MODE_PRIVATE
        ).getString("name", "Demo User");

        greeting.setText("Welcome, " + name);

        profileButton.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DashboardActivity.this,
                    ProfileActivity.class
            );

            startActivity(intent);
        });

        logoutButton.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DashboardActivity.this,
                    LoginActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);
        });
    }
}
