package com.example.wlasciwosciczcionek;

import android.os.Bundle;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView tvRozmiar, tvCytat;
    Button btnDalej;
    SeekBar sbRozmiar;
    String[] cytaty = {"Dzień dobry", "Good Morning", "Buenos Dias"};
    int indeks = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        tvRozmiar = findViewById(R.id.tvRozmiar);
        tvCytat = findViewById(R.id.tvCytat);
        btnDalej = findViewById(R.id.btnDalej);
        sbRozmiar = findViewById(R.id.sbRozmiar);

        sbRozmiar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tvRozmiar.setText("Rozmiar: " + progress);
                tvCytat.setTextSize(progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        tvCytat.setText(cytaty[0]);

        btnDalej.setOnClickListener(v -> {

            indeks = (indeks + 1) % cytaty.length;

            tvCytat.setText(cytaty[indeks]);

        });

    }
}