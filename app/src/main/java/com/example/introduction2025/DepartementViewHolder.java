package com.example.introduction2025;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.text.NumberFormat;
import java.util.Locale;

public class DepartementViewHolder extends RecyclerView.ViewHolder {
    private final NumberFormat format = NumberFormat.getIntegerInstance(Locale.FRANCE);
    private final TextView nom;
    private final TextView numero;
    private final TextView population;
    private final TextView prefecture;
    private final TextView populationPrefecture;
    private final ImageView carte;

    public DepartementViewHolder(View vue) {
        super(vue);
        nom = vue.findViewById(R.id.nom_dept);
        numero = vue.findViewById(R.id.num_dept);
        population = vue.findViewById(R.id.pop_dept);
        prefecture = vue.findViewById(R.id.nom_pref);
        populationPrefecture = vue.findViewById(R.id.hab_pref);
        carte = vue.findViewById(R.id.image);
    }

    public void afficher(Departement departement) {
        nom.setText(departement.getNom());
        numero.setText(departement.getNumero());
        population.setText(format.format(departement.getPopulation()));
        prefecture.setText(departement.getPrefecture());
        populationPrefecture.setText(format.format(departement.getPopulationPrefecture()));
        carte.setImageResource(departement.getCarte());
    }
}
