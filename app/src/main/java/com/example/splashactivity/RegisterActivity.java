package com.example.splashactivity;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;

public class RegisterActivity extends Activity {

    EditText name, email, password, confirmPassword;
    Button registerButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        confirmPassword = findViewById(R.id.confirmPassword);

        registerButton = findViewById(R.id.registerButton);

        registerButton.setOnClickListener(v -> {

            String n = name.getText().toString().trim();
            String e = email.getText().toString().trim();
            String p = password.getText().toString();
            String cp = confirmPassword.getText().toString();

            if (n.isEmpty() || e.isEmpty()
                    || p.isEmpty() || cp.isEmpty()) {

                Toast.makeText(this,
                        "All fields are required",
                        Toast.LENGTH_SHORT).show();
            }

            else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(e).matches()) {
                Toast.makeText(this,
                        "Invalid email",
                        Toast.LENGTH_SHORT).show();
            }

            else if (p.length() < 6) {
                Toast.makeText(this,
                        "Password must contain 6 characters",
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
                        .putString("name", n)
                        .putString("email", e)
                        .putString("password", p)
                        .apply();

                Toast.makeText(this,
                        "Registration Successful",
                        Toast.LENGTH_SHORT).show();

                startActivity(new Intent(
                        RegisterActivity.this,
                        LoginActivity.class
                ));

                finish();
            }
        });
    }
}
