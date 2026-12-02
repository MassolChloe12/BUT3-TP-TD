package com.example.introduction2025;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class DepartementAdapter extends RecyclerView.Adapter<DepartementViewHolder> {
    private final List<Departement> departements;

    public DepartementAdapter(List<Departement> departements) {
        this.departements = departements;
    }

    @NonNull
    @Override
    public DepartementViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int type) {
        View vue = LayoutInflater.from(parent.getContext()).inflate(R.layout.vue_item_liste, parent, false);
        return new DepartementViewHolder(vue);
    }

    @Override
    public void onBindViewHolder(@NonNull DepartementViewHolder holder, int position) {
        holder.afficher(departements.get(position));
    }

    @Override
    public int getItemCount() {
        return departements.size();
    }
}
