package org.example.StructureDonnees;

public class Liste<T> {
    private Cellule<T> cellule;

    public void add(T valeur) {
        if(cellule == null) {
            cellule = new Cellule<>(valeur);
        }
        else {
            Cellule<T> temp = cellule;

            for (int i=0; i<this.length(); i++) {
                temp = temp.getSuivante();
            }

            temp.setSuivante(new Cellule<>(valeur));
        }
    }

    public T get(int pos) {
        if(cellule == null) {
            return null;
        }
        else if(this.length() >= pos) {
           throw new IndexOutOfBoundsException("Position trop élevée ! (>length)");
        }
        else {
            Cellule<T> temp = cellule;

            for (int i=0; i<pos; i++) {
                temp = temp.getSuivante();
            }

            return temp.getValeur();
        }
    }

    public int length() {
        if(cellule == null) {
            return 0;
        }
        else {
            int cpt = 1;
            Cellule<T> temp = cellule;

            while(temp.getSuivante() != null) {
                temp = temp.getSuivante();
                cpt++;
            }

            return cpt;
        }
    }
}
