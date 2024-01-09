package com.example.ecodrop;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

public class RaccoltaIngombrante extends AppCompatActivity {

    private Spinner spinnerCategoria;
    private Button btnInvia;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_raccolta_ingombrante);

        spinnerCategoria = findViewById(R.id.spinnerCategoria);
        btnInvia = findViewById(R.id.btn_invia_Ingombrante);

        // Creare un ArrayAdapter per popolare il Spinner con le opzioni
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, R.array.categorie, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategoria.setAdapter(adapter);

        // Gestire l'azione quando l'utente seleziona un'opzione dal Spinner
        spinnerCategoria.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                String categoriaSelezionata = parentView.getItemAtPosition(position).toString();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // Gestisci il caso in cui nulla è selezionato, se necessario
            }
        });

        // Ottieni riferimento all'ImageView backArrow
        ImageView backArrowImageView = findViewById(R.id.backArrow);

        // Imposta il listener di clic
        backArrowImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Avvia l'activity Home quando l'ImageView viene cliccato
                Intent intent = new Intent(RaccoltaIngombrante.this, Home.class);
                startActivity(intent);
            }
        });

        btnInvia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Esegui l'azione desiderata quando l'utente preme Invia
                Toast.makeText(RaccoltaIngombrante.this, "Richiesta Inviata", Toast.LENGTH_SHORT).show();
            }
        });

    }
}