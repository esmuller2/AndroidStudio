package com.example.kalkulatorbmi;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText etWaga, etWzrost;
    TextView tvWaga, tvObliczoneBMI;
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

        btnOblicz = findViewById(R.id.btnOblicz);

        tvWaga = findViewById(R.id.tvWaga);
        tvObliczoneBMI = findViewById(R.id.tvObliczoneBMI);

        btnOblicz.setOnClickListener(v -> {

            tvObliczoneBMI.setText("Twoje BMI: ");

            etWaga = findViewById(R.id.etWaga);
            etWzrost = findViewById(R.id.etWzrost);

            if(TextUtils.isEmpty(etWaga.getText().toString()) || TextUtils.isEmpty(etWzrost.getText().toString()))
            {
                Toast.makeText(this, "Wpisz dane!", Toast.LENGTH_SHORT).show();
                return ;
            }


            double waga = Integer.parseInt(etWaga.getText().toString());
            double wzrost = Integer.parseInt(etWzrost.getText().toString());

            if(waga <= 0 || wzrost <= 0)
            {
                Toast.makeText(this, "Wartości muszą być większe od 0", Toast.LENGTH_SHORT).show();
                return ;
            }

            double mianownik = wzrost / 100;
            double obliczoneBMI = (waga) / (mianownik * mianownik);

            tvObliczoneBMI.append(String.format("%.2f", obliczoneBMI));

            if(obliczoneBMI < 18.5)
            {
                tvWaga.setText("Niedowaga");
            }
            else if(obliczoneBMI > 18.5 && obliczoneBMI < 25)
            {
                tvWaga.setText("Waga prawidłowa");
            }
            else if(obliczoneBMI > 25 && obliczoneBMI < 30)
            {
                tvWaga.setText("Nadwaga");
            }
            else if(obliczoneBMI > 30)
            {
                tvWaga.setText("Otyłość");
            }

        });

    }
}