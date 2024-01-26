package com.example.ecodrop;import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

public class Scanner extends AppCompatActivity {

    private Utente utente;
    private LinearLayout layoutDrinkInfo;
    private TextView txtDrinkInfo;
    private ImageView imageView;
    private int scanCount = 0;

    private String[] drinkInfoStrings = {
            "Caratteristiche generali del prodotto:\n- Materiale: Alluminio\n- Capacità: 330ml\n- Riciclabilità: Riciclabile\n- Smaltimento: Raccolta differenziata (contenitore per metallo)",
            "Scansione non riuscita. Riposizionare il prodotto.",
            "Caratteristiche generali del pacco di pasta:\n- Tipo: Pasta corta\n- Peso: 500g\n- Materiale: Carta\n- Riciclabilità: Riciclabile\n- Smaltimento: Raccolta differenziata (contenitore per carta)"
    };

    private int[] drinkImages = {
            R.drawable.placeholder_camera,
            R.drawable.placeholder_barcode_1,
            R.drawable.placeholder_barcode
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scanner);

        Intent intent = getIntent();
        utente = (Utente) intent.getSerializableExtra("utente");

        ImageView backArrowImageView = findViewById(R.id.backArrow);
        Button btnScanner = findViewById(R.id.btnScanner);
        layoutDrinkInfo = findViewById(R.id.layoutDrinkInfo);
        txtDrinkInfo = findViewById(R.id.txtDrinkInfo);
        imageView = findViewById(R.id.imageView);

        backArrowImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Scanner.this, Home.class);
                intent.putExtra("utente", utente);
                startActivity(intent);
            }
        });

        btnScanner.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                scanCount = (scanCount + 1) % drinkInfoStrings.length;
                txtDrinkInfo.setText(drinkInfoStrings[scanCount]);
                imageView.setImageResource(drinkImages[scanCount]);
                layoutDrinkInfo.setVisibility(View.VISIBLE);
            }
        });
    }
}