package com.example.rzutkoscmi;

import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    ImageView img1, img2, img3, img4, img5;
    Button btnRzut;
    TextView tvWynik;
    int liczba;
    int[] obrazy =
            {
                    R.drawable.kosc0,
                    R.drawable.kosc1,
                    R.drawable.kosc2,
                    R.drawable.kosc3,
                    R.drawable.kosc4,
                    R.drawable.kosc5,
                    R.drawable.kosc6
            };

    Random random = new Random();

    @RequiresApi(api = Build.VERSION_CODES.VANILLA_ICE_CREAM)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        img1 = findViewById(R.id.imgKosc1);
        img2 = findViewById(R.id.imgKosc2);
        img3 = findViewById(R.id.imgKosc3);
        img4 = findViewById(R.id.imgKosc4);
        img5 = findViewById(R.id.imgKosc5);

        btnRzut = findViewById(R.id.btnRzut);

        tvWynik = findViewById(R.id.tvWynik);

        ImageView[] obrazki = {img1, img2, img3, img4, img5};

        for (ImageView imageView : obrazki) {
            imageView.setImageResource(obrazy[0]);
        }

        tvWynik.setText("0");

        btnRzut.setOnClickListener(v -> {

            int suma = 0;

            for(int i = 0; i < obrazki.length; i++)
            {
                if(obrazki[i].getAlpha() != 0.5)
                {
                    liczba = random.nextInt(6) + 1;
                    suma += liczba;
                    obrazki[i].setImageResource(obrazy[liczba]);
                }
            }

            tvWynik.setText("" + suma);

        });

        for (int i = 0; i < obrazki.length; i++) {
            final int indeks = i;

            obrazki[i].setOnClickListener(v -> {
                if (obrazki[indeks].getAlpha() == 1.0f)
                {
                    obrazki[indeks].setAlpha(0.5f);
                } else
                {
                    obrazki[indeks].setAlpha(1.0f);
                }
            });
        }


    }
}