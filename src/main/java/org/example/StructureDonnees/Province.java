package org.example.StructureDonnees;

import org.example.StructureDonnees.Liste.Liste;

public class Province {
    private int numCapitale;
    private int population;
    private Liste<Integer> villes;
    private Liste<Integer> distances;

    public Province(int numCapitale, int population) {
        this.numCapitale = numCapitale;
        this.population = population;

        villes = new Liste<>();
        distances = new Liste<>();
    }

    public void addVille(int numVille, int distance, int population) {
        villes.add(numVille);
        distances.add(distance);
        this.population += population;
    }

    public Liste<Integer> getVilles() {
        return villes;
    }

    public Liste<Integer> getDistances() {
        return distances;
    }

    public int getCapitale() {
        return numCapitale;
    }

    public int getPopulation() {
        return population;
    }
}