package com.example.introduction2025;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.content.res.Resources;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        RecyclerView liste = findViewById(R.id.liste_departement);
        liste.setLayoutManager(new LinearLayoutManager(this));
        liste.setAdapter(new DepartementAdapter(chargerDepartements()));
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    private List<Departement> chargerDepartements() {
        Resources res = getResources();
        String[] noms = res.getStringArray(R.array.departements);
        String[] numeros = res.getStringArray(R.array.num_dept);
        String[] prefectures = res.getStringArray(R.array.prefecture);
        int[] populations = res.getIntArray(R.array.pop_departement);
        int[] populationsPref = res.getIntArray(R.array.pop_prefecture);
        int[] cartes = {R.drawable.cariege, R.drawable.caude, R.drawable.caveyron,
                R.drawable.cgard, R.drawable.chautegaronne, R.drawable.cgers, R.drawable.cherault,
                R.drawable.clot, R.drawable.clozere, R.drawable.chautespyrennees,
                R.drawable.cpyrenneesorientales, R.drawable.ctarn, R.drawable.ctarnetgaronne};
        List<Departement> departements = new ArrayList<>();
        for (int i = 0; i < noms.length; i++) {
            departements.add(new Departement(noms[i], numeros[i], populations[i], prefectures[i],
                    populationsPref[i], cartes[i]));
        }
        return departements;
    }
}
