package com.example.loginactivity;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private TextView tvWelcome, tvTotal;
    private CheckBox cbOptionA, cbOptionB, cbOptionC;

    private static final int PRICE_A = 50;
    private static final int PRICE_B = 30;
    private static final int PRICE_C = 20;

    private static final String LOG_TAG = MainActivity.class.getSimpleName();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Log.d(LOG_TAG, "MainActivity démarrée");

        initViews();

        displayUsername();

        setupCheckBoxListeners();

        updateTotal();
    }

    private void initViews() {
        tvWelcome = findViewById(R.id.tvWelcome);
        tvTotal = findViewById(R.id.tvTotal);
        cbOptionA = findViewById(R.id.cbOptionA);
        cbOptionB = findViewById(R.id.cbOptionB);
        cbOptionC = findViewById(R.id.cbOptionC);

        Log.d(LOG_TAG, "Composants initialisés");
    }

    private void displayUsername() {
        String username = getIntent().getStringExtra("username");

        if (username != null && !username.isEmpty()) {
            String welcomeMessage = "Bonjour " + username + "!";
            tvWelcome.setText(welcomeMessage);
            Log.d(LOG_TAG, "Utilisateur connecté: " + username);
        } else {
            tvWelcome.setText("Bonjour invité!");
            Log.w(LOG_TAG, "Aucun nom d'utilisateur reçu");
        }
    }

    private void setupCheckBoxListeners() {
        cbOptionA.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                Log.d(LOG_TAG, "Option A " + (isChecked ? "cochée" : "décochée"));
                updateTotal();
            }
        });

        cbOptionB.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                Log.d(LOG_TAG, "Option B " + (isChecked ? "cochée" : "décochée"));
                updateTotal();
            }
        });

        cbOptionC.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                Log.d(LOG_TAG, "Option C " + (isChecked ? "cochée" : "décochée"));
                updateTotal();
            }
        });
    }


    private void updateTotal() {
        int total = 0;

        if (cbOptionA.isChecked()) total += PRICE_A;
        if (cbOptionB.isChecked()) total += PRICE_B;
        if (cbOptionC.isChecked()) total += PRICE_C;

        String totalText = "Total : " + total + " DH";
        tvTotal.setText(totalText);

        Log.d(LOG_TAG, "Total calculé: " + total + " DH");
    }
}