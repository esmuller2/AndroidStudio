package com.example.rejestracja;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import androidx.core.view.WindowCompat;

public class MainActivity extends AppCompatActivity {

    EditText etEmail, etHaslo, etPHaslo;
    TextView tvWynik;
    Button btnZatwierdz;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        etEmail = findViewById(R.id.etEmail);
        etHaslo = findViewById(R.id.etHaslo);
        etPHaslo = findViewById(R.id.etPHaslo);

        tvWynik = findViewById(R.id.tvWynik);

        btnZatwierdz = findViewById(R.id.btnZatwierdz);

        tvWynik.setText("Autor: 000000000");

        btnZatwierdz.setOnClickListener(v -> {

            String email = etEmail.getText().toString();
            String haslo = etHaslo.getText().toString();
            String pHaslo = etPHaslo.getText().toString();

            if(!email.contains("@"))
            {
                tvWynik.setText("Nieprawidłowy adres e-mail");
                return;
            }

            if(pHaslo.isEmpty() || haslo.isEmpty() || !haslo.equals(pHaslo))
            {
                tvWynik.setText("Hasła się różnią");
                return;
            }

            tvWynik.setText("Witaj " + email);

        });

    }
}