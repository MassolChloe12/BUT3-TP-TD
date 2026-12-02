package com.example.introduction2025;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.*;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import org.json.*;
import java.text.Normalizer;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;

public class MainActivity extends AppCompatActivity {
    private static final String API = "https://geo.api.gouv.fr/";
    private RequestQueue file;
    private EditText postal, departement, commune;
    private TextView noms, codes;

    @Override
    protected void onCreate(Bundle etat) {
        super.onCreate(etat);
        setContentView(R.layout.activity_main);
        View contenu = findViewById(android.R.id.content);
        contenu.setOnApplyWindowInsetsListener((vue, insets) -> {
            vue.setPadding(insets.getSystemWindowInsetLeft(), insets.getSystemWindowInsetTop(),
                    insets.getSystemWindowInsetRight(), insets.getSystemWindowInsetBottom());
            return insets;
        });
        postal = findViewById(R.id.saisie_code_postal);
        departement = findViewById(R.id.saisie_departement);
        commune = findViewById(R.id.saisie_commune);
        noms = findViewById(R.id.zone_resultat);
        codes = findViewById(R.id.zone_resultat_code);
        file = BuildConfig.PROXY_IUT ? Volley.newRequestQueue(this, new GestionProxy())
                : Volley.newRequestQueue(this);
    }

    private void effacer(TextView resultat) {
        file.cancelAll(resultat);
        resultat.setText("");
    }

    public void clicAnnuler(View vue) {
        effacer(noms);
        postal.setText("");
    }

    public void clicAnnulerCode(View vue) {
        effacer(codes);
        departement.setText("");
        commune.setText("");
    }

    public void clicRechercher(View vue) {
        effacer(noms);
        String cp = postal.getText().toString().trim();
        if (!cp.matches("[0-9]{5}")) {
            message(cp.isEmpty() ? "Renseignez le code postal." : "Le code postal doit contenir cinq chiffres.");
            return;
        }
        rechercher("communes?fields=nom&codePostal=" + cp, noms, null);
    }

    public void clicRechercherCode(View vue) {
        effacer(codes);
        String dep = departement.getText().toString().trim().toUpperCase(Locale.ROOT);
        String ville = commune.getText().toString().trim();
        if (!dep.matches("0[1-9]|[1-8][0-9]|9[0-5]|2[AB]|97[1-46]") || dep.equals("20")) {
            message(dep.isEmpty() ? "Renseignez le département." : "Numéro de département invalide.");
            return;
        }
        if (ville.isEmpty()) {
            message("Renseignez la commune.");
            return;
        }
        rechercher("departements/" + dep + "/communes?fields=nom,codesPostaux", codes, ville);
    }

    private static String normaliser(String nom) {
        return Normalizer.normalize(nom, Normalizer.Form.NFD).toLowerCase(Locale.ROOT)
                .replaceAll("\\p{M}+", "").replaceAll("[-’'\\s]+", " ").trim();
    }

    private void rechercher(String chemin, TextView resultat, String ville) {
        JsonArrayRequest requete = new JsonArrayRequest(Request.Method.GET, API + chemin, null, lignes -> {
            Set<String> valeurs = new TreeSet<>();
            try {
                for (int i = 0; i < lignes.length(); i++) {
                    JSONObject ligne = lignes.getJSONObject(i);
                    String nom = ligne.getString("nom");
                    if (ville == null) {
                        valeurs.add(nom);
                    } else if (normaliser(ville).equals(normaliser(nom))) {
                        JSONArray postaux = ligne.getJSONArray("codesPostaux");
                        for (int k = 0; k < postaux.length(); k++) valeurs.add(postaux.getString(k));
                    }
                }
                if (valeurs.isEmpty()) {
                    message(ville == null ? "Aucune commune ne possède ce code postal."
                            : getString(R.string.code_postal_non_trouve, ville));
                } else {
                    resultat.setText(String.join("\n", valeurs));
                }
            } catch (JSONException e) {
                message("La réponse du serveur est illisible.");
            }
        }, this::erreur);
        requete.setTag(resultat);
        file.add(requete);
    }

    private void erreur(VolleyError erreur) {
        if (erreur instanceof TimeoutError) message("Le délai de réponse est dépassé.");
        else if (erreur.networkResponse != null) message("Erreur HTTP " + erreur.networkResponse.statusCode);
        else if (erreur instanceof ParseError) message("La réponse du serveur est illisible.");
        else message(getString(R.string.message_erreur_connexion));
    }

    private void message(String texte) {
        Toast.makeText(this, texte, Toast.LENGTH_LONG).show();
    }

    @Override
    protected void onDestroy() {
        file.cancelAll(requete -> true);
        file.stop();
        super.onDestroy();
    }
}
