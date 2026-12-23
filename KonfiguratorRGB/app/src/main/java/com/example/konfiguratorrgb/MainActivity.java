package com.example.konfiguratorrgb;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    SeekBar sbR, sbG, sbB;
    TextView tvR, tvG, tvB, tvHex, tvRGB;
    Button btnReset;
    View vKolor;
    int kolor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        sbR = findViewById(R.id.sbR);
        sbB = findViewById(R.id.sbB);
        sbG = findViewById(R.id.sbG);

        tvR = findViewById(R.id.tvR);
        tvG = findViewById(R.id.tvG);
        tvB = findViewById(R.id.tvB);
        tvHex = findViewById(R.id.tvHex);
        tvRGB = findViewById(R.id.tvRGB);

        btnReset = findViewById(R.id.btnReset);

        vKolor = findViewById(R.id.vKolor);

        SeekBar.OnSeekBarChangeListener wspolnyListener = new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                AktualizujKolor();
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        };

        sbR.setOnSeekBarChangeListener(wspolnyListener);
        sbG.setOnSeekBarChangeListener(wspolnyListener);
        sbB.setOnSeekBarChangeListener(wspolnyListener);

        btnReset.setOnClickListener(v -> {

            sbR.setProgress(0);
            sbG.setProgress(0);
            sbB.setProgress(0);

            AktualizujKolor();

        });

    }
    public void AktualizujKolor()
    {
        int r = sbR.getProgress();
        int g = sbG.getProgress();
        int b = sbB.getProgress();

        kolor = Color.rgb(r, g, b);
        vKolor.setBackgroundColor(kolor);

        tvR.setText(String.valueOf(r));
        tvG.setText(String.valueOf(g));
        tvB.setText(String.valueOf(b));

        tvHex.setText(String.format("#%02X%02X%02X", r, g, b));
        tvRGB.setText("RGB(" + r + ", " + g + ", " + b + ")");
    }
}