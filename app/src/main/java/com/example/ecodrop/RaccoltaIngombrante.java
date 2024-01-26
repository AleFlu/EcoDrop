package com.example.ecodrop;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

public class RaccoltaIngombrante extends AppCompatActivity {

    private Spinner spinnerCategoria;
    private Button btnInvia;
    private EditText editTextSottoscritto, editTextIndirizzo, editTextComuneIndirizzo, editTextTelefono, indirizzoRitiro, ingombrante;
    private Utente utente;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Intent intent = getIntent();
        utente = (Utente) intent.getSerializableExtra("utente");

        setContentView(R.layout.activity_raccolta_ingombrante);

        spinnerCategoria = findViewById(R.id.spinnerCategoria);
        btnInvia = findViewById(R.id.btn_invia_Ingombrante);
        editTextSottoscritto = findViewById(R.id.editTextSottoscritto);
        editTextIndirizzo = findViewById(R.id.editTextIndirizzo);
        editTextComuneIndirizzo = findViewById(R.id.editTextComuneIndirizzo);
        editTextTelefono = findViewById(R.id.editTextTelefono);
        indirizzoRitiro = findViewById(R.id.indirizzoRitiro);
        ingombrante = findViewById(R.id.ingombrante);

        // Creare un ArrayAdapter per popolare il Spinner con le opzioni
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, R.array.categorie, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategoria.setAdapter(adapter);

        // Ottieni riferimento all'ImageView backArrow
        ImageView backArrowImageView = findViewById(R.id.backArrow);

        // Imposta il listener di clic
        backArrowImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Avvia l'activity Home quando l'ImageView viene cliccato
                Intent intent = new Intent(RaccoltaIngombrante.this, Home.class);
                intent.putExtra("utente", utente);
                startActivity(intent);
            }
        });

        btnInvia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                inviaRichiesta();
            }
        });

    }

    private void inviaRichiesta() {
        // Ottieni il valore selezionato dallo spinner
        String categoria = spinnerCategoria.getSelectedItem().toString();

        // Verifica se uno dei campi è vuoto e mostra la segnalazione accanto al campo vuoto
        if (editTextSottoscritto.getText().toString().isEmpty()) {
            editTextSottoscritto.setError("Inserisci il tuo nome");
            Toast.makeText(RaccoltaIngombrante.this, "Completare campo", Toast.LENGTH_SHORT).show();
        } else if (editTextIndirizzo.getText().toString().isEmpty()) {
            editTextIndirizzo.setError("Inserisci il tuo indirizzo");
            Toast.makeText(RaccoltaIngombrante.this, "Completare campo", Toast.LENGTH_SHORT).show();
        } else if (editTextComuneIndirizzo.getText().toString().isEmpty()) {
            editTextComuneIndirizzo.setError("Inserisci il comune");
            Toast.makeText(RaccoltaIngombrante.this, "Completare campo", Toast.LENGTH_SHORT).show();
        } else if (editTextTelefono.getText().toString().isEmpty()) {
            editTextTelefono.setError("Inserisci il tuo numero di telefono");
            Toast.makeText(RaccoltaIngombrante.this, "Completare campo", Toast.LENGTH_SHORT).show();
        } else if (indirizzoRitiro.getText().toString().isEmpty()) {
            indirizzoRitiro.setError("Inserisci l'indirizzo di ritiro");
            Toast.makeText(RaccoltaIngombrante.this, "Completare campo", Toast.LENGTH_SHORT).show();
        } else if (ingombrante.getText().toString().isEmpty()) {
            ingombrante.setError("Inserisci la descrizione degli ingombranti");
            Toast.makeText(RaccoltaIngombrante.this, "Completare campo", Toast.LENGTH_SHORT).show();
        } else if (categoria.isEmpty()) {
            // Se non è stata selezionata una categoria
            Toast.makeText(this, "Seleziona una categoria", Toast.LENGTH_SHORT).show();
        } else {
            // Esegui l'azione desiderata quando l'utente preme Invia
            Toast.makeText(RaccoltaIngombrante.this, "Richiesta Inviata", Toast.LENGTH_SHORT).show();
            // Pulisci i campi dopo l'invio della richiesta
            editTextSottoscritto.setText("");
            editTextIndirizzo.setText("");
            editTextComuneIndirizzo.setText("");
            editTextTelefono.setText("");
            indirizzoRitiro.setText("");
            ingombrante.setText("");
            // Ripristina lo spinner alla selezione predefinita
            spinnerCategoria.setSelection(0);
        }
    }
}
