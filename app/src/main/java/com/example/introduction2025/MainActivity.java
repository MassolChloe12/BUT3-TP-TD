/*
 *  Interrogation du Web service geo.api.gouv.fr
 *  Exemple d'utilisation d'un Web service en consultation              03/23
 */
package com.example.introduction2025;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;


/**
 * TODO
 * @author
 * @version 1.0
 */
public class MainActivity extends AppCompatActivity {


    /**
     * URL pour consulter les informations relatives à un code postal
     */
    private static final String URL_COMMUNE = "https://geo.api.gouv.fr/communes?codePostal=%s";

    /**
     * URL pour consulter les communes d'un département
     */
    private static final String URL_DEPARTEMENT = "https://geo.api.gouv.fr/departements/%s/communes";


    /**
     * Zone de saisie du code postal
     */
    private EditText saisieCodePostal;

    /**
     * Zone de saisie du département
     */
    private EditText saisieDepartement;

    /**
     * Zone de saisie de la commune
     */
    private EditText saisieCommune;

    /**
     * Zone pour afficher le résultat de la recherche (liste communes)
     */
    private TextView zoneResultatCommune;

    /**
     * Zone pour afficher le résultat de la recherche (code postal)
     */
    private TextView zoneResultatCode;

    /**
     * File d'attente
     */
    private RequestQueue fileRequete;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // widgets recherche commune à partir du code postal
        saisieCodePostal = findViewById(R.id.saisie_code_postal);
        zoneResultatCommune = findViewById(R.id.zone_resultat);

        // widgets recherche code postal à partir de département et commune
        saisieDepartement = findViewById(R.id.saisie_departement);
        saisieCommune = findViewById(R.id.saisie_commune);
        zoneResultatCode = findViewById(R.id.zone_resultat_code);
    }



    /* ================================================================================
     *                     RECHERCHE COMMUNES A PARTIR DU CODE POSTAL
     * ================================================================================
     */

    /**
     * Efface toutes les zones de saisie et de résultat
     *
     * @param view Bouton à l'origine du clic
     */
    public void clicAnnuler(View view) {
        saisieCodePostal.setText("");
        zoneResultatCommune.setText("");
    }

    /**
     * Invoquée lors du clic sur le bouton rechercher
     *
     * @param view Bouton à l'origine du clic
     */
    public void clicRechercher(View view) {
        if (saisieCodePostal.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, R.string.message_saisie_manquante, Toast.LENGTH_LONG).show();
            return;
        }

        try {
            String codePostal = URLEncoder.encode(saisieCodePostal.getText().toString(), "UTF-8");
            String url = String.format(URL_COMMUNE, codePostal);

            JsonArrayRequest requeteVolley = new JsonArrayRequest(Request.Method.GET, url, null,
                    new Response.Listener<JSONArray>() {
                        @Override
                        public void onResponse(JSONArray reponse) {
                            renseignerResultatCommune(reponse);
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError erreur) {
                            zoneResultatCommune.setText(R.string.message_erreur);
                            Toast.makeText(MainActivity.this, R.string.message_erreur_connexion, Toast.LENGTH_LONG).show();
                        }
                    });
            getFileRequete().add(requeteVolley);
        } catch (UnsupportedEncodingException erreur) {
            Toast.makeText(this, R.string.message_erreur_encodage, Toast.LENGTH_LONG).show();
        }
    }

    public void renseignerResultatCommune(JSONArray reponse) {
        try {
            if (reponse.length() == 0) {
                zoneResultatCommune.setText(R.string.message_non_trouve);
                return;
            }

            StringBuilder resultatFormate = new StringBuilder();
            JSONObject commune;
            for (int i = 0; i < reponse.length(); i++) {
                commune = reponse.getJSONObject(i);
                resultatFormate.append(" . ").append(commune.getString("nom"));
            }

            zoneResultatCommune.setText(resultatFormate.toString());
        } catch (JSONException erreur) {
            Toast.makeText(this, R.string.message_non_trouve, Toast.LENGTH_LONG).show();
        }
    }







    /* ================================================================================
     *                     RECHERCHE CODE POSTAL A PARTIR DE COMMUNE
     * ================================================================================
     */

    /**
     * Efface toutes les zones de saisie et de résultat (recherche code postal)
     *
     * @param view Bouton à l'origine du clic
     */
    public void clicAnnulerCode(View view) {
        saisieDepartement.setText("");
        saisieCommune.setText("");
        zoneResultatCode.setText("");
    }


    /**
     * Invoquée lors du clic sur le bouton rechercher un code postal
     *
     * @param view Bouton à l'origine du clic
     */
    public void clicRechercherCode(View view) {
        if (saisieDepartement.getText().toString().trim().isEmpty() || saisieCommune.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, R.string.message_saisie_manquante, Toast.LENGTH_LONG).show();
            return;
        }

        try {
            String departement = URLEncoder.encode(saisieDepartement.getText().toString(), "UTF-8");
            String url = String.format(URL_DEPARTEMENT, departement);

            JsonArrayRequest requeteVolley = new JsonArrayRequest(Request.Method.GET, url, null,
                    new Response.Listener<JSONArray>() {
                        @Override
                        public void onResponse(JSONArray reponse) {
                            setZoneResultatCodeAvecObjetJson(reponse);
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError erreur) {
                            zoneResultatCode.setText(R.string.message_erreur);
                            Toast.makeText(MainActivity.this, R.string.message_erreur_connexion, Toast.LENGTH_LONG).show();
                        }
                    });
            getFileRequete().add(requeteVolley);
        } catch (UnsupportedEncodingException erreur) {
            Toast.makeText(this, R.string.message_erreur_encodage, Toast.LENGTH_LONG).show();
        }
    }

    public void setZoneResultatCodeAvecObjetJson(JSONArray reponse) {
        String communeRecherche = saisieCommune.getText().toString();

        try {
            if (reponse.length() == 0) {
                zoneResultatCode.setText(R.string.message_non_trouve_code);
                return;
            }

            StringBuilder resultatFormate = new StringBuilder();
            JSONObject commune;
            for (int i = 0; i < reponse.length(); i++) {
                commune = reponse.getJSONObject(i);

                if (communeRecherche.equalsIgnoreCase(commune.getString("nom"))) {
                    JSONArray codesPostaux = commune.getJSONArray("codesPostaux");
                    for (int j = 0; j < codesPostaux.length(); j++) {
                        resultatFormate.append(codesPostaux.getString(j)).append(" ");
                    }
                }
            }

            if (resultatFormate.length() == 0) {
                zoneResultatCode.setText(R.string.message_non_trouve_code);
            } else {
                zoneResultatCode.setText(resultatFormate.toString());
            }
        } catch (JSONException erreur) {
            Toast.makeText(this, R.string.message_non_trouve_code, Toast.LENGTH_LONG).show();
        }
    }


    private RequestQueue getFileRequete() {
        if (fileRequete == null) {

            // notez en argument la présence d'un objet pour gérer le proxy
            fileRequete = Volley.newRequestQueue(this, new GestionProxy());
        }
        // sinon
        return fileRequete;
    }
}
