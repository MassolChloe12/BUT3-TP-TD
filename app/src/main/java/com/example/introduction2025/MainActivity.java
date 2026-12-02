package com.example.introduction2025;

import android.app.Activity;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import android.widget.Toolbar;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends Activity {
    private final List<Integer> coefficients = new ArrayList<>();
    private final List<Integer> parcours = new ArrayList<>();
    private ArrayAdapter<String> adaptateur;
    private Toolbar barre;
    private int filtre;

    @Override
    protected void onCreate(Bundle etat) {
        super.onCreate(etat);
        setContentView(R.layout.activity_main);
        View racine = findViewById(R.id.activity_main);
        int marge = getResources().getDimensionPixelSize(R.dimen.activity_horizontal_margin);
        int verticale = getResources().getDimensionPixelSize(R.dimen.activity_vertical_margin);
        racine.setOnApplyWindowInsetsListener((vue, insets) -> {
            vue.setPadding(marge + insets.getSystemWindowInsetLeft(), verticale + insets.getSystemWindowInsetTop(),
                    marge + insets.getSystemWindowInsetRight(), verticale + insets.getSystemWindowInsetBottom());
            return insets;
        });
        barre = findViewById(R.id.barre_menu);
        setActionBar(barre);
        barre.setTitle(R.string.texte_titre);
        ListView liste = findViewById(R.id.liste_module);
        adaptateur = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1);
        liste.setAdapter(adaptateur);
        afficher(etat == null ? R.id.toutes : etat.getInt("filtre", R.id.toutes));
        registerForContextMenu(liste);
        liste.setOnItemClickListener((parent, vue, position, id) -> liste.showContextMenuForChild(vue));
    }

    @Override
    protected void onSaveInstanceState(Bundle etat) {
        super.onSaveInstanceState(etat);
        etat.putInt("filtre", filtre);
    }

    private void afficher(int choix) {
        filtre = choix;
        adaptateur.setNotifyOnChange(false);
        adaptateur.clear();
        coefficients.clear();
        parcours.clear();
        ajouterGroupe(R.id.commun, R.string.commun, R.array.tronc_commun, R.array.coef_tronc_commun);
        ajouterGroupe(R.id.parcours_a, R.string.parcours_a, R.array.parcours_A, R.array.coef_parcours_A);
        ajouterGroupe(R.id.parcours_d, R.string.parcours_d, R.array.parcours_B, R.array.coef_parcours_B);
        adaptateur.notifyDataSetChanged();
        barre.setSubtitle(filtre == R.id.toutes ? R.string.toutes : parcours.get(0));
    }

    private void ajouterGroupe(int option, int libelle, int nomsId, int coefficientsId) {
        if (filtre != R.id.toutes && filtre != option) return;
        String[] noms = getResources().getStringArray(nomsId);
        int[] valeurs = getResources().getIntArray(coefficientsId);
        for (int i = 0; i < noms.length; i++) {
            adaptateur.add(noms[i]);
            coefficients.add(valeurs[i]);
            parcours.add(libelle);
        }
    }

    private String getParcours(int position) {
        return getString(parcours.get(position));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_general, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.toutes || id == R.id.commun || id == R.id.parcours_a || id == R.id.parcours_d) {
            afficher(id);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View vue, ContextMenu.ContextMenuInfo info) {
        super.onCreateContextMenu(menu, vue, info);
        int position = ((AdapterView.AdapterContextMenuInfo) info).position;
        menu.setHeaderTitle(adaptateur.getItem(position));
        getMenuInflater().inflate(R.menu.menu_contextuel, menu);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.annuler) return true;
        int position = ((AdapterView.AdapterContextMenuInfo) item.getMenuInfo()).position;
        String nom = adaptateur.getItem(position);
        String message;
        if (id == R.id.voir_coefficient) {
            message = getString(R.string.message_toast_coef, nom, coefficients.get(position) / 10.0);
        } else if (id == R.id.voir_parcours) {
            message = getString(R.string.message_parcours, nom, getParcours(position));
        } else {
            return super.onContextItemSelected(item);
        }
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
        return true;
    }
}
