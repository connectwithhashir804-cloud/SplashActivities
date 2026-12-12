package com.example.splashactivity;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;

public class ForgotPasswordActivity extends Activity {

    EditText email;
    Button recoverButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        email = findViewById(R.id.email);
        recoverButton = findViewById(R.id.recoverButton);

        recoverButton.setOnClickListener(v -> {

            String e = email.getText().toString().trim();

            if (e.isEmpty()) {
                Toast.makeText(this,
                        "Please enter your email",
                        Toast.LENGTH_SHORT).show();
            }

            else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(e).matches()) {
                Toast.makeText(this,
                        "Invalid email",
                        Toast.LENGTH_SHORT).show();
            }

            else {

                String savedEmail = getSharedPreferences(
                        "UserData", MODE_PRIVATE
                ).getString("email", "demo@example.com");

                if (e.equals(savedEmail)) {

                    getSharedPreferences("UserData", MODE_PRIVATE)
                            .edit()
                            .putString("recoveryEmail", e)
                            .apply();

                    Toast.makeText(this,
                            "Recovery request successful",
                            Toast.LENGTH_SHORT).show();

                    startActivity(new Intent(
                            ForgotPasswordActivity.this,
                            ResetPasswordActivity.class
                    ));

                } else {
                    Toast.makeText(this,
                            "Email not registered",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
