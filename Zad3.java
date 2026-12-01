package com.example.sortowanieliczb;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText txtLiczby;
    Button btnSortuj, btnWyczysc;
    TextView txtWynikLiczby, txtBlad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtLiczby = findViewById(R.id.txtLiczby);
        btnSortuj = findViewById(R.id.btnSortuj);
        btnWyczysc = findViewById(R.id.btnWyczysc);
        txtWynikLiczby = findViewById(R.id.txtWynikLiczby);
        txtBlad = findViewById(R.id.txtBlad);

        btnSortuj.setOnClickListener(v -> {
            String tekst = txtLiczby.getText().toString().trim();

            txtBlad.setText("");
            txtWynikLiczby.setText("");

            if (tekst.isEmpty()) {
                txtBlad.setText("Wprowadź 10 liczb całkowitych!");
                return;
            }

            String[] elementy = tekst.split("[,\\s]+");

            if (elementy.length != 10) {
                txtBlad.setText("Musisz podać dokładnie 10 liczb!");
                return;
            }

            int[] liczby = new int[10];

            try {
                for (int i = 0; i < 10; i++) {
                    liczby[i] = Integer.parseInt(elementy[i]);
                }
            } catch (NumberFormatException e) {
                txtBlad.setText("Wprowadź poprawne liczby całkowite!");
                return;
            }

            // Sortowanie bąbelkowe malejąco
            for (int i = 0; i < liczby.length - 1; i++) {
                for (int j = 0; j < liczby.length - 1 - i; j++) {
                    if (liczby[j] < liczby[j + 1]) {
                        int pomocnicza = liczby[j];
                        liczby[j] = liczby[j + 1];
                        liczby[j + 1] = pomocnicza;
                    }
                }
            }

            StringBuilder wynik = new StringBuilder();

            for (int i = 0; i < liczby.length; i++) {
                wynik.append(liczby[i]);

                if (i < liczby.length - 1) {
                    wynik.append(", ");
                }
            }

            txtWynikLiczby.setText(wynik.toString());
        });

        btnWyczysc.setOnClickListener(v -> {
            txtLiczby.setText("");
            txtWynikLiczby.setText("");
            txtBlad.setText("");
        });
    }
}
