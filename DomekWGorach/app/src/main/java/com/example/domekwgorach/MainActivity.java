package com.example.domekwgorach;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView tvPolubienia;
    Button btnPolub, btnUsun;
    int polubienia = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        tvPolubienia = findViewById(R.id.tvPolubienia);
        btnPolub = findViewById(R.id.btnPolub);
        btnUsun = findViewById(R.id.btnUsun);

        btnPolub.setOnClickListener(v -> {
            polubienia ++;
            tvPolubienia.setText(polubienia + " polubień");
        });

        btnUsun.setOnClickListener(v -> {
            if(polubienia > 0)
            {
                polubienia --;
                tvPolubienia.setText(polubienia + " polubień");
            }
        });

    }
}