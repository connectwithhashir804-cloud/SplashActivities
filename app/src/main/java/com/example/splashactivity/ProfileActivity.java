package com.example.splashactivity;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.TextView;
import android.widget.Button;

public class ProfileActivity extends Activity {

    TextView profileName, profileEmail;
    Button logoutButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        profileName = findViewById(R.id.profileName);
        profileEmail = findViewById(R.id.profileEmail);
        logoutButton = findViewById(R.id.logoutButton);

        String name = getSharedPreferences(
                "UserData", MODE_PRIVATE
        ).getString("name", "Demo User");

        String email = getSharedPreferences(
                "UserData", MODE_PRIVATE
        ).getString("email", "demo@example.com");

        profileName.setText("Name: " + name);
        profileEmail.setText("Email: " + email);

        logoutButton.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ProfileActivity.this,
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
