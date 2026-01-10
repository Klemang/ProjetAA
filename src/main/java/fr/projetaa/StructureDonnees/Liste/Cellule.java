package fr.projetaa.StructureDonnees.Liste;

import fr.projetaa.StructureDonnees.File.File;

/**
 * Classe qui represente une cellule.
 * Utilisee notamment pour le chainage des {@link Liste} et {@link File}.
 *
 * @param <T> le type de la donnee stockee dans la cellule
 */
public class Cellule<T> {
    /** La valeur stockee dans la cellule */
    private T valeur;

    /** La prochaine cellule */
    private Cellule<T> suivante;


    /**
     * Constructeur avec parametre
     *
     * @param valeur la valeur a stocker dans la cellule
     */
    public Cellule(T valeur) {
        this.valeur = valeur;
    }

    /**
     * Getter pour recuperer la valeur stockee
     *
     * @return la valeur
     */
    public T getValeur() {
        return valeur;
    }

    /**
     * Setter qui permet de modifier la valeur stockee dans la cellule
     *
     * @param valeur la nouvelle valeur
     */
    public void setValeur(T valeur) {
        this.valeur = valeur;
    }

    /**
     * Setter qui permet de changer la prochaine cellule
     *
     * @param suivante la nouvelle prochaine cellule
     */
    public void setSuivante(Cellule<T> suivante) {
        this.suivante = suivante;
    }

    /**
     * Getter pour recuperer la prochaine cellule
     *
     * @return la prochaine cellule
     */
    public Cellule<T> getSuivante() {
        return suivante;
    }
}
