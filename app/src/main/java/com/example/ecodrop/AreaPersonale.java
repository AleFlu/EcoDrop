package com.example.ecodrop;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class AreaPersonale extends AppCompatActivity {

    private TextView benvenutoTextView;
    private TextView textViewNome;
    private TextView textViewDataNascita;
    private TextView textViewCitta;
    private TextView textViewPassword;
    private Button logoutBtn;
    private Button modificaPasswordBtn;
    private Button homeBtn;  // Aggiunto pulsante Home
    private Utente utente;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_area_personale);

        Intent intent = getIntent();
        utente = (Utente) intent.getSerializableExtra("utente");

        benvenutoTextView = findViewById(R.id.BenvenutoUsername);
        textViewNome = findViewById(R.id.TextViewNome);
        textViewDataNascita = findViewById(R.id.TextViewDataNascita);
        textViewCitta = findViewById(R.id.TextViewCitta);
        textViewPassword = findViewById(R.id.TextViewPassword);

        benvenutoTextView.setText(getString(R.string.benvenuto_testo, utente.getUsername()));
        textViewNome.setText(getString(R.string.Nome, utente.getUsername()));
        textViewDataNascita.setText(getString(R.string.data_nascita, utente.getDataNascita()));
        textViewCitta.setText(getString(R.string.citta_testo, utente.getCitta()));
        textViewPassword.setText(getString(R.string.password, utente.getPassword()));

        logoutBtn = findViewById(R.id.logout_btn);
        modificaPasswordBtn = findViewById(R.id.modifica_password_btn);
        homeBtn = findViewById(R.id.Home_btn);  // Inizializza il pulsante Home

        logoutBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent loginIntent = new Intent(AreaPersonale.this, Accedi.class);
                startActivity(loginIntent);
                finish();
            }
        });

        modificaPasswordBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if ("admin".equals(utente.getUsername()) && "admin".equals(utente.getPassword())) {
                    Toast.makeText(AreaPersonale.this, "La password dell'Admin non può essere modificata", Toast.LENGTH_SHORT).show();
                } else {
                    Intent modificaPasswordIntent = new Intent(AreaPersonale.this, ModificaPassword.class);
                    modificaPasswordIntent.putExtra("utente", utente);
                    startActivity(modificaPasswordIntent);
                }
            }
        });

        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Torna all'activity Home
                Intent homeIntent = new Intent(AreaPersonale.this, Home.class);
                homeIntent.putExtra("utente", utente);
                utente = (Utente) intent.getSerializableExtra("utente");
                startActivity(homeIntent);
                finish();
            }
        });
    }
}
