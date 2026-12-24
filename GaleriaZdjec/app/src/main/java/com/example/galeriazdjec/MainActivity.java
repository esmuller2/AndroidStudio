package com.example.galeriazdjec;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView tvNazwa, tvNumer;
    Button btnPoprzedni, btnNastepny;
    ImageView ivZdjecie;

    int[] zdjecia =
            {
                    R.drawable.gory,
                    R.drawable.las,
                    R.drawable.jezioro,
                    R.drawable.morze
            };

    String[] nazwy =
            {
                    "Góry",
                    "Las",
                    "Jezioro",
                    "Morze"
            };

    int indeks = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        tvNazwa = findViewById(R.id.tvNazwaObrazku);
        tvNumer = findViewById(R.id.tvNumerZdjecia);

        btnNastepny = findViewById(R.id.btnNastepny);
        btnPoprzedni = findViewById(R.id.btnPoprzedni);

        ivZdjecie = findViewById(R.id.ivZdjecie);

        AktualizujZdjecie();

        btnNastepny.setOnClickListener(v -> {

            indeks = (indeks + 1) % 4;
            AktualizujZdjecie();

        });

        btnPoprzedni.setOnClickListener(v -> {

            indeks = (indeks - 1 + 4) % 4;
            AktualizujZdjecie();

        });

    }

    public void AktualizujZdjecie()
    {
        ivZdjecie.setImageResource(zdjecia[indeks]);
        tvNazwa.setText(nazwy[indeks]);
        tvNumer.setText("Zdjęcie " + (indeks + 1) + "/4");
    }
}