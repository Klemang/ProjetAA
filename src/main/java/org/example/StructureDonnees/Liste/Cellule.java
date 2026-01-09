package org.example.StructureDonnees.Liste;

public class Cellule<T> {
    private T valeur;
    private Cellule<T> suivante;


    public Cellule(T valeur) {
        this.valeur = valeur;
    }


    public T getValeur() {
        return valeur;
    }

    public void setValeur(T valeur) {
        this.valeur = valeur;
    }

    public void setSuivante(Cellule<T> suivante) {
        this.suivante = suivante;
    }

    public Cellule<T> getSuivante() {
        return suivante;
    }
}
