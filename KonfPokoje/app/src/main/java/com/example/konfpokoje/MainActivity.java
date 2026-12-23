package com.example.konfpokoje;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

public class MainActivity extends AppCompatActivity {
    Spinner spinner;
    EditText etLiczbaNocy;
    Button btnOblicz;
    TextView tvWynik;
    CheckBox cbSniadanie;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        spinner = findViewById(R.id.spinner);
        etLiczbaNocy = findViewById(R.id.etLiczbaNocy);
        btnOblicz = findViewById(R.id.btnOblicz);
        cbSniadanie = findViewById(R.id.cbSniadanie);
        tvWynik = findViewById(R.id.tvWynik);

        btnOblicz.setOnClickListener(v -> {

            String tmp = etLiczbaNocy.getText().toString().trim();

            if (tmp.isEmpty()) {
                Toast.makeText(this, "Podaj liczbę nocy!", Toast.LENGTH_SHORT).show();
                tvWynik.setText("Kosz pobytu: zł");
                return;
            }

            int liczbaNocy = Integer.parseInt(tmp);

            if (liczbaNocy <= 0) {
                Toast.makeText(this, "Liczba nocy musi być większa od 0!", Toast.LENGTH_SHORT).show();
                tvWynik.setText("Kosz pobytu: zł");
                return;
            }

            int cenaZaNoc = 0;
            int indeks = spinner.getSelectedItemPosition();

            switch (indeks) {
                case 0:
                    cenaZaNoc = 150;
                    break;
                case 1:
                    cenaZaNoc = 250;
                    break;
                case 2:
                    cenaZaNoc = 400;
                    break;
            }

            if (cbSniadanie.isChecked()) {
                cenaZaNoc += 30;
            }

            int cenaCalkowita = liczbaNocy * cenaZaNoc;
            tvWynik.setText("Koszt pobytu: " + cenaCalkowita + " zł");

        });

    }
}