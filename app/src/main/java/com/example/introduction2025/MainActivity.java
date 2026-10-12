package com.example.introduction2025;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends Activity {

    private ArrayList<String> ressources;
    private ArrayList<Integer> coefficients;
    private ArrayAdapter<String> adaptateur;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView listeModules = findViewById(R.id.liste_module);

        ressources = new ArrayList<>();
        coefficients = new ArrayList<>();

        // Un seul adaptateur pour toutes les listes
        adaptateur = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                ressources
        );

        listeModules.setAdapter(adaptateur);

        // Afficher toutes les ressources au lancement
        afficherToutesLesRessources();

        // Clic sur une ressource
        listeModules.setOnItemClickListener(
                (parent, view, position, id) -> {

                    String nomRessource = ressources.get(position);

                    // Les coefficients sont stockés x10
                    double coefficient =
                            coefficients.get(position) / 10.0;

                    String message = getString(
                            R.string.message_toast_coef,
                            nomRessource,
                            coefficient
                    );

                    Toast.makeText(
                            MainActivity.this,
                            message,
                            Toast.LENGTH_LONG
                    ).show();
                }
        );
    }

    // Afficher les ressources d'un groupe
    private void afficherGroupe(
            int idRessources,
            int idCoefficients) {

        adaptateur.clear();
        coefficients.clear();

        ajouterGroupe(idRessources, idCoefficients);

        adaptateur.notifyDataSetChanged();
    }

    // Ajouter les ressources et leurs coefficients
    private void ajouterGroupe(
            int idRessources,
            int idCoefficients) {

        String[] noms =
                getResources().getStringArray(idRessources);

        int[] coefs =
                getResources().getIntArray(idCoefficients);

        if (noms.length != coefs.length) {
            throw new IllegalStateException(
                    "Ressources et coefficients de tailles différentes"
            );
        }

        adaptateur.addAll(Arrays.asList(noms));

        for (int coef : coefs) {
            coefficients.add(coef);
        }
    }

    // Afficher les 15 ressources
    private void afficherToutesLesRessources() {

        adaptateur.clear();
        coefficients.clear();

        ajouterGroupe(
                R.array.tronc_commun,
                R.array.coef_tronc_commun
        );

        ajouterGroupe(
                R.array.parcours_A,
                R.array.coef_parcours_A
        );

        ajouterGroupe(
                R.array.parcours_B,
                R.array.coef_parcours_B
        );

        adaptateur.notifyDataSetChanged();
    }

    // Bouton : toutes les ressources
    public void clicTous(View view) {
        afficherToutesLesRessources();
    }

    // Bouton : tronc commun
    public void clicTroncCommun(View view) {
        afficherGroupe(
                R.array.tronc_commun,
                R.array.coef_tronc_commun
        );
    }

    // Bouton : parcours A
    public void clicAxeA(View view) {
        afficherGroupe(
                R.array.parcours_A,
                R.array.coef_parcours_A
        );
    }

    // Bouton : parcours D
    // Dans les fichiers Moodle, ce tableau s'appelle parcours_B
    public void clicAxeB(View view) {
        afficherGroupe(
                R.array.parcours_B,
                R.array.coef_parcours_B
        );
    }
}
