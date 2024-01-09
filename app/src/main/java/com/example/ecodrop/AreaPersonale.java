package com.example.ecodrop;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;

public class AreaPersonale extends AppCompatActivity {

    private TextView benvenutoTextView;
    private Button logoutBtn;
    private Button modificaPasswordBtn;
    private Utente utente;
    private List<Utente> listaUtenti;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_area_personale);

        // Ricevi l'oggetto Utente dall'intent
        Intent intent = getIntent();
        utente = (Utente) intent.getSerializableExtra("utente");

        // Recupera la lista degli utenti dall'applicazione globale
        MyApplication myApplication = (MyApplication) getApplicationContext();
        listaUtenti = myApplication.getListaUtenti();

        // Visualizza il benvenuto con l'username dell'utente
        benvenutoTextView = findViewById(R.id.BenvenutoUsername);
        benvenutoTextView.setText(getString(R.string.benvenuto_testo, utente.getUsername()));

        // Visualizza la città dell'utente
        TextView textViewCitta = findViewById(R.id.TextViewCitta);
        textViewCitta.setText(getString(R.string.citta_testo, utente.getCitta()));

        // Visualizza la data di nascita dell'utente
        TextView textViewDataNascita = findViewById(R.id.TextViewDataNascita);
        textViewDataNascita.setText(getString(R.string.data_nascita, utente.getDataNascita()));

        // Visualizza la data di nascita dell'utente
        TextView textViewPassword = findViewById(R.id.TextViewPassword);
        textViewDataNascita.setText(getString(R.string.password, utente.getPassword()));

        // Aggiungi il listener per il pulsante Logout
        logoutBtn = findViewById(R.id.logout_btn);
        logoutBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Torna alla pagina di login
                Intent loginIntent = new Intent(AreaPersonale.this, Accedi.class);
                startActivity(loginIntent);
                finish(); // Chiudi l'Activity corrente
            }
        });

        // Aggiungi il listener per il pulsante Modifica Password
        modificaPasswordBtn = findViewById(R.id.modifica_password_btn);
        modificaPasswordBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Verifica se l'username e la password sono uguali ad "Admin"
                if (utente.getUsername().equals("admin") && utente.getPassword().equals("admin")) {
                    // Visualizza un messaggio di errore
                    Toast.makeText(AreaPersonale.this, "La password dell'Admin non può essere modificata", Toast.LENGTH_SHORT).show();
                } else {
                    // Apri l'Activity per la modifica della password
                    Intent modificaPasswordIntent = new Intent(AreaPersonale.this, ModificaPassword.class);
                    modificaPasswordIntent.putExtra("utente", utente);
                    startActivity(modificaPasswordIntent);
                }
            }
        });
    }
}