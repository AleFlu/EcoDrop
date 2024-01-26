package com.example.ecodrop;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Segnalazioni extends AppCompatActivity {

    private EditText etName, etEmail, etSubject, etMessage;
    private Button btnInviaSegnalazione;
    private Utente utente;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_segnalazioni);

        Intent intent = getIntent();
        utente = (Utente) intent.getSerializableExtra("utente");

        etName = findViewById(R.id.et_name);
        etEmail = findViewById(R.id.et_email);
        etSubject = findViewById(R.id.et_subject);
        etMessage = findViewById(R.id.et_message);
        btnInviaSegnalazione = findViewById(R.id.btn_invia_segnalazione);

        btnInviaSegnalazione.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                inviaSegnalazione();
            }
        });

        // Ottieni riferimento all'ImageView backArrow
        ImageView backArrowImageView = findViewById(R.id.backArrow);

        // Imposta il listener di clic
        backArrowImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Avvia l'activity Home quando l'ImageView viene cliccato
                Intent intent = new Intent(Segnalazioni.this, Home.class);
                intent.putExtra("utente", utente);
                startActivity(intent);
            }
        });
    }

    private void inviaSegnalazione() {
        // Ottieni i valori dai campi di testo
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String subject = etSubject.getText().toString().trim();
        String message = etMessage.getText().toString().trim();

        // Verifica se i campi sono vuoti
        if (name.isEmpty()) {
            etName.setError("Inserisci il tuo nome");
            Toast.makeText(Segnalazioni.this, "Completare campo", Toast.LENGTH_SHORT).show();
        } else if (email.isEmpty()) {
            etEmail.setError("Inserisci il tuo indirizzo email");
            Toast.makeText(Segnalazioni.this, "Completare campo", Toast.LENGTH_SHORT).show();
        } else if (subject.isEmpty()) {
            etSubject.setError("Inserisci l'oggetto della segnalazione");
            Toast.makeText(Segnalazioni.this, "Completare campo", Toast.LENGTH_SHORT).show();
        } else if (message.isEmpty()) {
            etMessage.setError("Inserisci il testo della segnalazione");
            Toast.makeText(Segnalazioni.this, "Completare campo", Toast.LENGTH_SHORT).show();
        } else {
            // Qui puoi inserire la logica per inviare la segnalazione, ad esempio, a un server.

            // Mostra un messaggio di conferma
            Toast.makeText(this, "Segnalazione inviata", Toast.LENGTH_SHORT).show();

            // Pulisci i campi dopo l'invio della segnalazione
            etName.setText("");
            etEmail.setText("");
            etSubject.setText("");
            etMessage.setText("");
        }
    }
}
