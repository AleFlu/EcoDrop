package com.example.ecodrop;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

public class CalendarioRaccolta extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calendario_raccolta);
        // Ottieni riferimento all'ImageView backArrow
        ImageView backArrowImageView = findViewById(R.id.backArrow);

        // Imposta il listener di clic
        backArrowImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Avvia l'activity Home quando l'ImageView viene cliccato
                Intent intent = new Intent(CalendarioRaccolta.this, Home.class);
                startActivity(intent);
            }
        });
    }
}