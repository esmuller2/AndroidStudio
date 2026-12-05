package com.example.menedzerurzadzen;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnZatwierdz, btnWlaczWylacz;
    TextView tvNumerPrania, tvWlaczWylacz;
    EditText etNumerPrania;
    boolean wlaczony = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnZatwierdz = findViewById(R.id.btnZatwierdz);
        btnWlaczWylacz = findViewById(R.id.btnWlaczanieWylaczanie);

        tvNumerPrania = findViewById(R.id.tvNumerPrania);
        tvWlaczWylacz = findViewById(R.id.tvWlaczonyWylaczony);

        etNumerPrania = findViewById(R.id.etNumerProgramu);

        btnZatwierdz.setOnClickListener(v -> {

            tvNumerPrania.setText("Numer prania: nie podano");

            if(TextUtils.isEmpty(etNumerPrania.getText().toString().trim()))
            {
                return;
            }

            int numerPrania = Integer.parseInt(etNumerPrania.getText().toString().trim());

            if(numerPrania < 1 || numerPrania > 12)
            {
                return ;
            }

            tvNumerPrania.setText("Numer Prania: " + numerPrania);

        });

        btnWlaczWylacz.setOnClickListener(v -> {

            if(wlaczony)
            {
                tvWlaczWylacz.setText("Odkurzacz: włączony");
                btnWlaczWylacz.setText("Wyłącz");
                wlaczony = false;
            }
            else if(!wlaczony)
            {
                tvWlaczWylacz.setText("Odkurzacz: wyłączony");
                btnWlaczWylacz.setText("Włącz");
                wlaczony = true;
            }

        });

    }
}