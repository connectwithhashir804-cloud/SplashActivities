package com.example.splashactivity;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;

public class ResetPasswordActivity extends Activity {

    EditText password, confirmPassword;
    Button resetButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        password = findViewById(R.id.password);
        confirmPassword = findViewById(R.id.confirmPassword);
        resetButton = findViewById(R.id.resetButton);

        resetButton.setOnClickListener(v -> {

            String p = password.getText().toString();
            String cp = confirmPassword.getText().toString();

            if (p.isEmpty() || cp.isEmpty()) {
                Toast.makeText(this,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT).show();
            }

            else if (p.length() < 6) {
                Toast.makeText(this,
                        "Password must be at least 6 characters",
                        Toast.LENGTH_SHORT).show();
            }

            else if (!p.equals(cp)) {
                Toast.makeText(this,
                        "Passwords do not match",
                        Toast.LENGTH_SHORT).show();
            }

            else {

                getSharedPreferences("UserData", MODE_PRIVATE)
                        .edit()
                        .putString("password", p)
                        .apply();

                Toast.makeText(this,
                        "Password updated successfully",
                        Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(
                        ResetPasswordActivity.this,
                        LoginActivity.class
                );

                intent.setFlags(
                        Intent.FLAG_ACTIVITY_NEW_TASK |
                                Intent.FLAG_ACTIVITY_CLEAR_TASK
                );

                startActivity(intent);
            }
        });
    }
}
