package org.example.StructureDonnees.File;

public class Element {
    private int id;
    private int valeur;

    public Element(int id, int valeur) {
        this.id = id;
        this.valeur = valeur;
    }

    public int getId() {
        return id;
    }

    public int getValeur() {
        return valeur;
    }
}