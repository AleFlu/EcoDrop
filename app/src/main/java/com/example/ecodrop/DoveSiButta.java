package com.example.ecodrop;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

public class DoveSiButta extends AppCompatActivity {


    private EditText inputRifiuto;
    private Button submitButton;
    private TextView risultatoTextView;
    private ImageView risultatoImageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dove_si_butta);

        inputRifiuto = findViewById(R.id.inputRifiuto);
        submitButton = findViewById(R.id.submitButton);
        risultatoTextView = findViewById(R.id.risultatoTextView);
        risultatoImageView = findViewById(R.id.risultatoImageView);
        ImageView backArrowImageView = findViewById(R.id.backArrow);


        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                cercaRifiuto();
            }
        });

        // Imposta il listener di clic
        backArrowImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Avvia l'activity Home quando l'ImageView viene cliccato
                Intent intent = new Intent(DoveSiButta.this, Home.class);
                startActivity(intent);
            }
        });

    }

    private void cercaRifiuto() {
        String ricerca = inputRifiuto.getText().toString().toLowerCase();
        String messaggio;
        int immagineRisorsa = 0;

        if (ricerca.equals("carta")) {
            messaggio = "Devi gettare la carta nella raccolta carta.";
           // immagineRisorsa = R.drawable.carta;
        } else if (ricerca.equals("plastica")) {
            messaggio = "Devi gettare la plastica nella raccolta plastica.";
            //immagineRisorsa = R.drawable.plastica;
        } else if (ricerca.equals("secco")) {
            messaggio = "Devi gettare i rifiuti secchi nella raccolta rifiuti secchi.";
            //immagineRisorsa = R.drawable.secco;
        } else if (ricerca.equals("vetro")) {
            messaggio = "Devi gettare il vetro nella raccolta vetro.";
           // immagineRisorsa = R.drawable.vetro;
        } else if (ricerca.equals("umido")) {
            messaggio = "Devi gettare i rifiuti umidi nella raccolta rifiuti umidi.";
            //immagineRisorsa = R.drawable.umido;
        } else {
            messaggio = "Rifiuto non trovato. Per favore, cerca un rifiuto valido.";
        }

        risultatoTextView.setText(messaggio);

        if (immagineRisorsa != 0) {
            risultatoImageView.setImageResource(immagineRisorsa);
            risultatoImageView.setVisibility(View.VISIBLE);
        } else {
            risultatoImageView.setVisibility(View.GONE);
        }
    }
}