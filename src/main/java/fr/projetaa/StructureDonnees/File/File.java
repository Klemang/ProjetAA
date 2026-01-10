package fr.projetaa.StructureDonnees.File;

import fr.projetaa.StructureDonnees.Liste.Cellule;

/**
 * Classe qui represente une strucutre de donnees de type File a priorite.
 * Plus la valeur de l'{@link Element} est petite est plus l'element sera au debut de la file.
 */
public class File {

    /** Premiere cellule de la file */
    private Cellule<Element> cellule;


    /**
     * Methode pour ajouter un nouvel {@link Element} a la file
     *
     * @param valeur l'element a ajoute
     */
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


    /**
     * Methode pour retirer le premier element de la file
     *
     * @return le premier element supprime
     */
    public Element pop() {
        if (isEmpty()) return null;

        Cellule<Element> res = cellule;
        cellule = cellule.getSuivante();
        return res.getValeur();
    }

    /**
     * Methode pour determiner si la file est vide ou non
     *
     * @return retourne Vrai si la file est vide, Faux sinon
     */
    public boolean isEmpty() {
        return cellule == null;
    }
}