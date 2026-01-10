package fr.projetaa.StructureDonnees;

import fr.projetaa.StructureDonnees.Liste.Liste;
import fr.projetaa.calculProvinces;

/**
 * Classe qui represente une province, compose d'une capitale et de villes.
 * Utilisee notamment dans le troisieme programme
 *
 * @see calculProvinces
 */
public class Province {
    /** Le numero du sommet qui est la capitale de la province */
    private int numCapitale;

    /** Le nombre de population dans la province */
    private int population;

    /** La liste des villes (hors capitale) qui font partie de la province */
    private Liste<Integer> villes;

    /** La liste des distances de chaque ville de la province (depuis la capitale) */
    private Liste<Integer> distances;

    /**
     * Constructeur avec parametres
     *
     * @param numCapitale le numero du sommet qui va representer la capitale
     * @param population la population de cette capitale
     */
    public Province(int numCapitale, int population) {
        this.numCapitale = numCapitale;
        this.population = population;

        villes = new Liste<>();
        distances = new Liste<>();
    }

    /**
     * Methode pour ajouter une ville a la province
     *
     * @param numVille le numero de la ville
     * @param distance la distance depuis la capitale jusqu'a cette ville
     * @param population la population de cette ville
     */
    public void addVille(int numVille, int distance, int population) {
        villes.add(numVille);
        distances.add(distance);
        this.population += population;
    }

    /**
     * Getter pour recuperer la liste des villes de la province
     *
     * @return la liste des villes de la province
     */
    public Liste<Integer> getVilles() {
        return villes;
    }

    /**
     * Getter pour recuperer la liste des distances de chauqe ville de la province depuis la capitale
     *
     * @return la liste des distance de chaque ville depuis la capitale
     */
    public Liste<Integer> getDistances() {
        return distances;
    }

    /**
     * Getter pour recuperer le numero de la capitale
     *
     * @return le numero du sommet qui correspond a la capitale
     */
    public int getCapitale() {
        return numCapitale;
    }

    /**
     * Getter pour recuperer la population totale de la province
     *
     * @return la population totale
     */
    public int getPopulation() {
        return population;
    }
}