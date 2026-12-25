package com.example.wizytauweterynarza;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    TextView tvWiek, tvKomunikat;
    EditText etDaneWlasciciela, etPowodWizyty, etCzas;
    Button btnOk;
    ListView lvZwierzeta;
    SeekBar sbWiek;
    int wiek;
    String zwierze;
    ArrayList<String> lista = new ArrayList<String>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        lvZwierzeta = findViewById(R.id.lvZwierzeta);
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item, lista);
        lvZwierzeta.setAdapter(adapter);

        lista.add("Pies");
        lista.add("Kot");
        lista.add("Świnka morska");

        adapter.notifyDataSetChanged();

        tvWiek = findViewById(R.id.tvWiek);
        tvKomunikat = findViewById(R.id.tvKomunikat);

        etDaneWlasciciela = findViewById(R.id.etDaneWlasciciela);
        etPowodWizyty = findViewById(R.id.etPowodWizyty);
        etCzas = findViewById(R.id.etCzas);

        btnOk = findViewById(R.id.btnOk);

        sbWiek = findViewById(R.id.sbWiek);

        sbWiek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tvWiek.setText("Ile ma lat? " + progress);
                wiek = progress;
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        lvZwierzeta.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                zwierze = (String) lvZwierzeta.getItemAtPosition(position);

                if(position == 0)
                {
                    sbWiek.setMax(18);
                }
                else if(position == 1)
                {
                    sbWiek.setMax(20);
                }
                else if(position == 2)
                {
                    sbWiek.setMax(9);
                }

            }
        });

        btnOk.setOnClickListener(v -> {

            String dane = etDaneWlasciciela.getText().toString().trim();
            String powod = etPowodWizyty.getText().toString().trim();
            String data = etCzas.getText().toString().trim();

            tvKomunikat.setText(dane + ", " + zwierze + ", " + wiek + ", " + powod + ", " + data);

        });

    }
}