package com.example.listazakupow;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    TextView tvLiczbaP;
    EditText etProdukt;
    Button btnWyczysc, btnDodaj;
    ListView lvLista;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        ArrayList<String> listaProduktow = new ArrayList<String>();

        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, listaProduktow);

        tvLiczbaP = findViewById(R.id.tvLiczbaP);
        etProdukt = findViewById(R.id.etProdukt);
        btnWyczysc = findViewById(R.id.btnWyczysc);
        btnDodaj = findViewById(R.id.btnDodaj);
        lvLista = findViewById(R.id.lvLista);

        lvLista.setAdapter(adapter);

        tvLiczbaP.setText("Liczba produktów: " + listaProduktow.size());

        btnDodaj.setOnClickListener(v -> {

            String produkt = etProdukt.getText().toString();

            if(produkt.trim().isEmpty())
            {
                Toast.makeText(this, "Pole nie może być puste", Toast.LENGTH_SHORT).show();
                return ;
            }

            listaProduktow.add(produkt);
            tvLiczbaP.setText("Liczba produktów: " + listaProduktow.size());
            adapter.notifyDataSetChanged();
            etProdukt.setText("");

        });

        btnWyczysc.setOnClickListener(v -> {
            listaProduktow.clear();
            tvLiczbaP.setText("Liczba produktów: " + listaProduktow.size());
            adapter.notifyDataSetChanged();
        });

        lvLista.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                listaProduktow.remove(position);
                tvLiczbaP.setText("Liczba produktów: " + listaProduktow.size());
                adapter.notifyDataSetChanged();

            }
        });

    }
}