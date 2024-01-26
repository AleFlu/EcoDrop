package com.example.ecodrop;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Home extends AppCompatActivity {

    private ImageView AccountIcon;
    private Button btnRaccoltaIngombrante;
    private Utente utente;
    private MyApplication myApp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        Intent intent = getIntent();
        utente = (Utente) intent.getSerializableExtra("utente");
        getSupportActionBar().hide();
        AccountIcon = findViewById(R.id.AccountIcon);
        btnRaccoltaIngombrante = findViewById(R.id.btnRaccoltaIngombrante);

        Button btnSegnalazioni = findViewById(R.id.segnalazioniBtn);
        btnSegnalazioni.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home.this, Segnalazioni.class);
                intent.putExtra("utente", utente);
                startActivity(intent);
            }
        });

        btnRaccoltaIngombrante.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home.this, RaccoltaIngombrante.class);
                intent.putExtra("utente", utente);
                startActivity(intent);
            }
        });

        Button btnCalendario = findViewById(R.id.btnCalendarioDiRaccolta);
        btnCalendario.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home.this, CalendarioRaccolta.class);
                intent.putExtra("utente", utente);
                startActivity(intent);
            }
        });

        Button btnDoveSiButta = findViewById(R.id.btnDoveSiButta);
        btnDoveSiButta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home.this, DoveSiButta.class);
                intent.putExtra("utente", utente);
                startActivity(intent);
            }
        });

        Button btnScanner = findViewById(R.id.btnScanner);
        btnScanner.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home.this, Scanner.class);
                intent.putExtra("utente", utente);
                startActivity(intent);
            }
        });

        AccountIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (utente.getUsername().equals("null") && utente.getPassword().equals("null")) {
                    Toast.makeText(Home.this, "Area Personale non disponibile\nEsegui l'accesso.", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(Home.this, Accedi.class);
                    startActivity(intent);
                } else {
                    Intent intent = new Intent(Home.this, AreaPersonale.class);
                    intent.putExtra("utente", utente);
                    startActivity(intent);
                }
            }
        });
    }
}
