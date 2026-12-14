package com.example.biletykalkulator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    RadioButton rbNormalny, rbUlgowy, rbVIP;
    TextView tvWyswietlWynik;
    EditText etLiczbaBiletow;
    Button btnOblicz;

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

        rbNormalny = findViewById(R.id.rbNormalny);
        rbUlgowy = findViewById(R.id.rbUlgowy);
        rbVIP = findViewById(R.id.rbVip);

        btnOblicz = findViewById(R.id.btnOblicz);

        tvWyswietlWynik = findViewById(R.id.tvWyswietl);

        etLiczbaBiletow = findViewById(R.id.etLiczbaBiletow);

        btnOblicz.setOnClickListener(v -> {

           if(etLiczbaBiletow.getText().toString().isEmpty())
           {
               Toast.makeText(this, "Podaj liczbę biletów!", Toast.LENGTH_SHORT).show();
               tvWyswietlWynik.setText("Cena zamówienia: 0 zł");
               return ;
           }

           int liczbaBiletow = Integer.parseInt(etLiczbaBiletow.getText().toString());

           if(liczbaBiletow <= 0)
           {
               Toast.makeText(this, "Liczba musi być większa od 0", Toast.LENGTH_SHORT).show();
               tvWyswietlWynik.setText("Cena zamówienia: 0 zł");
               return ;
           }

           int suma = 0;

           if(rbNormalny.isChecked())
           {
               suma = 30 * liczbaBiletow;
           }
           else if(rbUlgowy.isChecked())
           {
               suma = 20 * liczbaBiletow;
           }
           else if(rbVIP.isChecked())
           {
               suma = 50 * liczbaBiletow;
           }

           tvWyswietlWynik.setText("Cena zamówienia: " + suma + " zł");

        });

    }
}