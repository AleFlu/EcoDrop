package com.example.ecodrop;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class CalendarioRaccolta extends AppCompatActivity implements CalendarAdapter.OnItemListener {

    private TextView monthYearText;
    private RecyclerView calendarRecyclerView;
    private LocalDate selectedDate;
    private Utente utente;

    // Aggiunto array per memorizzare il tipo di raccolta per ogni giorno
    private ArrayList<String> collectionTypes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Intent intent = getIntent();
        utente = (Utente) intent.getSerializableExtra("utente");

        setContentView(R.layout.activity_calendario_raccolta);

        // Ottieni riferimento all'ImageView backArrow
        ImageView backArrowImageView = findViewById(R.id.backArrow);

        // Imposta il listener di clic
        backArrowImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Avvia l'activity Home quando l'ImageView viene cliccato
                Intent intent = new Intent(CalendarioRaccolta.this, Home.class);
                intent.putExtra("utente", utente);
                startActivity(intent);
            }
        });

        initWidgets();
        selectedDate = LocalDate.now();
        setMonthView();
    }

    private void initWidgets() {
        calendarRecyclerView = findViewById(R.id.calendarRecyclerView);
        monthYearText = findViewById(R.id.monthYearTV);
        collectionTypes = new ArrayList<>();
    }

    private void setMonthView() {
        monthYearText.setText(monthYearFromDate(selectedDate));
        ArrayList<String> daysInMonth = daysInMonthArray(selectedDate);

        // Inizializza i tipi di raccolta per ogni giorno
        for (int i = 0; i < daysInMonth.size(); i++) {
            collectionTypes.add(getWasteTypeForDay(i + 1)); // Aggiunto il tipo di raccolta in base al giorno
        }

        CalendarAdapter calendarAdapter = new CalendarAdapter(daysInMonth, collectionTypes, this);
        RecyclerView.LayoutManager layoutManager = new GridLayoutManager(getApplicationContext(), 7);
        calendarRecyclerView.setLayoutManager(layoutManager);
        calendarRecyclerView.setAdapter(calendarAdapter);
    }

    // Metodo aggiunto per ottenere il tipo di raccolta in base al giorno
    private String getWasteTypeForDay(int dayOfMonth) {
        switch (dayOfMonth % 7) {
            case 1: // Lunedì
                return "umido";
            case 2: // Martedì
                return "secco";
            case 3: // Mercoledì
                return "vetro";
            case 4: // Giovedì
                return "carta";
            case 5: // Venerdì
                return "umido";
            case 6: // Sabato
                return "plastica";
            default:
                return "";
        }
    }

    private ArrayList<String> daysInMonthArray(LocalDate date) {
        ArrayList<String> daysInMonthArray = new ArrayList<>();
        YearMonth yearMonth = YearMonth.from(date);

        int daysInMonth = yearMonth.lengthOfMonth();

        LocalDate firstOfMonth = selectedDate.withDayOfMonth(1);
        int dayOfWeek = firstOfMonth.getDayOfWeek().getValue();

        for (int i = 1; i <= 42; i++) {
            if (i <= dayOfWeek || i > daysInMonth + dayOfWeek) {
                daysInMonthArray.add("");
            } else {
                daysInMonthArray.add(String.valueOf(i - dayOfWeek));
            }
        }
        return daysInMonthArray;
    }

    private String monthYearFromDate(LocalDate date) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM yyyy");
        return date.format(formatter);
    }

    // Metodo aggiunto per impostare il tipo di raccolta per un giorno specifico
    public void setCollectionTypeForDay(int position, String type) {
        collectionTypes.set(position, type);
    }

    public void previousMonthAction(View view) {
        selectedDate = selectedDate.minusMonths(1);
        setMonthView();
    }

    public void nextMonthAction(View view) {
        selectedDate = selectedDate.plusMonths(1);
        setMonthView();
    }

    @Override
    public void onItemClick(int position, String dayText) {
        if (!dayText.equals("")) {
            String collectionType = collectionTypes.get(position);
            String message = "Selected Date " + dayText + " " + monthYearFromDate(selectedDate) +
                    "\nWaste Collection Type: " + collectionType;
            Toast.makeText(this, message, Toast.LENGTH_LONG).show();
        }
    }
}
