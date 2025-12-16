package com.example.loginactivity;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private Button btnLogin;

    private static final String LOG_TAG = LoginActivity.class.getSimpleName();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        initViews();

        Log.d(LOG_TAG, "LoginActivity démarrée");

        setupLoginButton();
    }

    private void initViews() {
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
    }

    private void setupLoginButton() {
        btnLogin.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (validateFields(username, password)) {
                checkCredentials(username, password);
            }
        });
    }

    private boolean validateFields(String username, String password) {
        boolean isValid = true;

        if (TextUtils.isEmpty(username)) {
            etUsername.setError("Username requis");
            etUsername.requestFocus();
            isValid = false;
        }

        if (TextUtils.isEmpty(password)) {
            etPassword.setError("Password requis");
            etPassword.requestFocus();
            isValid = false;
        }

        return isValid;
    }

    private void checkCredentials(String username, String password) {
        final String CORRECT_USERNAME = "admin";
        final String CORRECT_PASSWORD = "1234";

        if (username.equals(CORRECT_USERNAME) && password.equals(CORRECT_PASSWORD)) {
            Log.d(LOG_TAG, "Login réussi pour l'utilisateur: " + username);

            Intent intent = new Intent(LoginActivity.this, MainActivity.class);

            intent.putExtra("username", username);

            startActivity(intent);

            finish();

        } else {
            Log.d(LOG_TAG, "Login échoué - Identifiants incorrects");

            Toast.makeText(this, "Wrong credentials!", Toast.LENGTH_SHORT).show();

            etPassword.setText("");
            etPassword.requestFocus();
        }
    }
}