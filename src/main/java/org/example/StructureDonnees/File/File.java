package org.example.StructureDonnees.File;

import org.example.StructureDonnees.Liste.Cellule;

public class File {

    private Cellule<Element> cellule;


    public void add(Element valeur) {
        if (cellule == null || valeur.getValeur() < cellule.getValeur().getValeur()) {
            Cellule<Element> cell = new Cellule<>(valeur);
            cell.setSuivante(cellule);
            cellule = cell;
            return;
        }


        Cellule<Element> temp = cellule;
        while (temp.getSuivante() != null && temp.getSuivante().getValeur().getValeur() < valeur.getValeur()) {
            temp = temp.getSuivante();
        }

        Cellule<Element> cell = new Cellule<>(valeur);
        cell.setSuivante(temp.getSuivante());
        temp.setSuivante(cell);
    }


    public Element pop() {
        if (isEmpty()) return null;

        Cellule<Element> res = cellule;
        cellule = cellule.getSuivante();
        return res.getValeur();
    }

    public int length() {
        if (cellule == null) return 0;

        int cpt = 1;
        Cellule<Element> temp = cellule;
        while (temp.getSuivante() != null) {
            temp = temp.getSuivante();
            cpt++;
        }
        return cpt;
    }

    public boolean isEmpty() {
        return cellule == null;
    }
}