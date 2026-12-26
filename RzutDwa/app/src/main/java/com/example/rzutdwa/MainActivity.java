package com.example.rzutdwa;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    ImageView iv1, iv2, iv3, iv4, iv5;
    Button btnRzut, btnReset;
    TextView tvWynikLosowania, tvWynikGry;

    int[] obrazy = {
            R.drawable.question,
            R.drawable.k1,
            R.drawable.k2,
            R.drawable.k3,
            R.drawable.k4,
            R.drawable.k5,
            R.drawable.k6
    };

    int wynikGry = 0;
    Random rand = new Random();
    ImageView[] obrazki;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        iv1 = findViewById(R.id.iv1);
        iv2 = findViewById(R.id.iv2);
        iv3 = findViewById(R.id.iv3);
        iv4 = findViewById(R.id.iv4);
        iv5 = findViewById(R.id.iv5);

        obrazki = new ImageView[]{iv1, iv2, iv3, iv4, iv5};

        btnReset = findViewById(R.id.btnReset);
        btnRzut = findViewById(R.id.btnRzut);

        tvWynikGry = findViewById(R.id.tvWynikGry);
        tvWynikLosowania = findViewById(R.id.tvWynikLosowania);

        WyswietlObrazy();

        btnRzut.setOnClickListener(v -> {
            int[] tablicaLiczb = new int[5];

            LosujLiczby(tablicaLiczb);

            for (int i = 0; i < obrazki.length; i++) {
                obrazki[i].setImageResource(obrazy[tablicaLiczb[i]]);
            }

            int suma = ZliczElementy(tablicaLiczb);
            wynikGry += suma;

            tvWynikLosowania.setText("Wynik tego losowania: " + suma);
            tvWynikGry.setText("Wynik gry: " + wynikGry);
        });

        btnReset.setOnClickListener(v -> {
            wynikGry = 0;
            WyswietlObrazy();
            tvWynikLosowania.setText("Wynik tego losowania: 0");
            tvWynikGry.setText("Wynik gry: " + wynikGry);
        });
    }

    public void LosujLiczby(int[] tablicaLiczb) {
        for (int i = 0; i < tablicaLiczb.length; i++) {
            tablicaLiczb[i] = rand.nextInt(6) + 1;
        }
    }

    public int ZliczElementy(int[] tablicaLiczb) {
        int suma = 0;
        int[] tablicaPomocnicza = new int[7];

        for (int i = 1; i <= 6; i++) {
            for (int j = 0; j < tablicaLiczb.length; j++) {
                if (tablicaLiczb[j] == i) {
                    tablicaPomocnicza[i] += 1;
                }
            }
        }

        for (int i = 1; i < tablicaPomocnicza.length; i++) {
            if (tablicaPomocnicza[i] > 1) {
                suma += i * tablicaPomocnicza[i];
            }
        }

        return suma;
    }

    public void WyswietlObrazy() {
        for (int i = 0; i < obrazki.length; i++) {
            obrazki[i].setImageResource(obrazy[0]);
        }
    }
}
