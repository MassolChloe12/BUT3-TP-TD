package com.example.introduction2025;

public class Departement {
    private String nom;
    private String numero;
    private int population;
    private String prefecture;
    private int populationPrefecture;
    private int carte;

    public Departement(String nom, String numero, int population, String prefecture, int populationPrefecture, int carte) {
        this.nom = nom;
        this.numero = numero;
        this.population = population;
        this.prefecture = prefecture;
        this.populationPrefecture = populationPrefecture;
        this.carte = carte;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public int getPopulation() {
        return population;
    }

    public void setPopulation(int population) {
        this.population = population;
    }

    public String getPrefecture() {
        return prefecture;
    }

    public void setPrefecture(String prefecture) {
        this.prefecture = prefecture;
    }

    public int getPopulationPrefecture() {
        return populationPrefecture;
    }

    public void setPopulationPrefecture(int populationPrefecture) {
        this.populationPrefecture = populationPrefecture;
    }

    public int getCarte() {
        return carte;
    }

    public void setCarte(int carte) {
        this.carte = carte;
    }
}
