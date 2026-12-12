package com.example.splashactivity;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;

public class LoginActivity extends Activity {

    EditText email, password;
    Button loginButton, registerButton, forgotButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        email = findViewById(R.id.email);
        password = findViewById(R.id.password);

        loginButton = findViewById(R.id.loginButton);
        registerButton = findViewById(R.id.registerButton);
        forgotButton = findViewById(R.id.forgotButton);

        loginButton.setOnClickListener(v -> {

            String e = email.getText().toString().trim();
            String p = password.getText().toString();

            if (e.isEmpty() || p.isEmpty()) {
                Toast.makeText(this, "Fill all fields",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(e).matches()) {
                Toast.makeText(this, "Invalid email",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            String savedEmail = getSharedPreferences(
                    "UserData", MODE_PRIVATE
            ).getString("email", "demo@example.com");

            String savedPassword = getSharedPreferences(
                    "UserData", MODE_PRIVATE
            ).getString("password", "123456");

            if (e.equals(savedEmail) && p.equals(savedPassword)) {

                startActivity(new Intent(
                        LoginActivity.this,
                        DashboardActivity.class
                ));

                finish();

            } else {

                Toast.makeText(this, "Invalid login details",
                        Toast.LENGTH_SHORT).show();
            }
        });

        registerButton.setOnClickListener(v -> {
            startActivity(new Intent(
                    LoginActivity.this,
                    RegisterActivity.class
            ));
        });

        forgotButton.setOnClickListener(v -> {
            startActivity(new Intent(
                    LoginActivity.this,
                    ForgotPasswordActivity.class
            ));
        });
    }
}
