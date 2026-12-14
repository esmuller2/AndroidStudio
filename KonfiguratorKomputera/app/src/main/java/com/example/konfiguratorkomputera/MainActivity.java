package com.example.konfiguratorkomputera;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Switch;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    CheckBox cbRam, cbSsd, cbKarta;
    Switch swMontaz;
    Button btnOblicz;
    TextView tvWynik;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        cbRam = findViewById(R.id.cbRam);
        cbSsd = findViewById(R.id.cbSsd);
        cbKarta = findViewById(R.id.cbKarta);

        swMontaz = findViewById(R.id.swMontaz);

        btnOblicz = findViewById(R.id.btnOblicz);

        tvWynik = findViewById(R.id.tvWynik);


        btnOblicz.setOnClickListener(v ->
        {

            int cena = 2000;

            if(cbRam.isChecked())
            {
                cena += 200;
            }

            if(cbSsd.isChecked())
            {
                cena += 300;
            }

            if(cbKarta.isChecked())
            {
                cena += 800;
            }

            if(swMontaz.isChecked())
            {
                cena += 150;
            }

            tvWynik.setText("Cena wynosi: " + cena + " zł");

        });
    }
}