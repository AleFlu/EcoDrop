package com.example.ecodrop;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

class CalendarAdapter extends RecyclerView.Adapter<CalendarViewHolder> {
    private final ArrayList<String> daysOfMonth;
    private final ArrayList<String> collectionType; // Aggiunto per il tipo di raccolta dei rifiuti
    private final OnItemListener onItemListener;

    public CalendarAdapter(ArrayList<String> daysOfMonth, ArrayList<String> collectionType, OnItemListener onItemListener) {
        this.daysOfMonth = daysOfMonth;
        this.collectionType = collectionType;
        this.onItemListener = onItemListener;
    }

    @NonNull
    @Override
    public CalendarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View view = inflater.inflate(R.layout.calendar_cell, parent, false);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = (int) (parent.getHeight() * 0.166666666);
        return new CalendarViewHolder(view, onItemListener);
    }

    @Override
    public void onBindViewHolder(@NonNull CalendarViewHolder holder, int position) {
        String dayText = daysOfMonth.get(position);
        holder.dayOfMonth.setText(dayText);

        // Verifica se la data è vuota
        if (!dayText.isEmpty()) {
            // Se la data non è vuota, imposta il colore del tipo di raccolta
            String type = collectionType.get(position);
            switch (type) {
                case "umido":
                    holder.colorView.setBackgroundColor(holder.itemView.getContext().getResources().getColor(R.color.brown));
                    break;
                case "secco":
                    holder.colorView.setBackgroundColor(holder.itemView.getContext().getResources().getColor(R.color.gray));
                    break;
                case "carta":
                    holder.colorView.setBackgroundColor(holder.itemView.getContext().getResources().getColor(R.color.yellow));
                    break;
                case "plastica":
                    holder.colorView.setBackgroundColor(holder.itemView.getContext().getResources().getColor(R.color.blue));
                    break;
                case "vetro":
                    holder.colorView.setBackgroundColor(holder.itemView.getContext().getResources().getColor(R.color.bgSegnalazioni));
                    break;
                // Aggiungi altri casi per tipi di rifiuti aggiuntivi
                default:
                    // Nasconde la View del colore se non c'è un tipo specifico
                    holder.colorView.setVisibility(View.GONE);
                    break;
            }

            // Imposta il tipo di raccolta
            holder.collectionType.setText(type);
            holder.collectionType.setText(""); //eliminando questo appaiono per ogni giorno le scritte
        } else {
            // Se la data è vuota, nasconde la View del colore
            holder.colorView.setVisibility(View.GONE);
            // Imposta il tipo di raccolta come vuoto
            holder.collectionType.setText("");
        }
    }

    @Override
    public int getItemCount() {
        return daysOfMonth.size();
    }

    // Metodo aggiunto per impostare il tipo di raccolta per un giorno specifico
    public void setCollectionTypeForDay(int position, String type) {
        collectionType.set(position, type);

        // Notifica l'adattatore della modifica
        notifyItemChanged(position);
    }

    public interface OnItemListener {
        void onItemClick(int position, String dayText);
    }
}
