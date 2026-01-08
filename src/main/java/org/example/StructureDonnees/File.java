package org.example.StructureDonnees;

public class File {

    private Cellule<Integer> cellule;


    public void add(int valeur) {

        if (cellule == null) {
            Cellule<Integer> cell = new Cellule<>(valeur);
            cellule = cell;
            return;
        }


        Cellule<Integer> temp = cellule;
        while (temp.getSuivante() != null && temp.getSuivante().getValeur() < valeur) {
            temp = temp.getSuivante();
        }

        Cellule<Integer> cell = new Cellule<>(valeur);
        cell.setSuivante(temp.getSuivante());
        temp.setSuivante(cell);
    }

    public int pop() {
        Cellule<Integer> res = cellule;
        cellule = cellule.getSuivante();

        return res.getValeur();
    }

    public void set(int pos, int valeur) {
        if(cellule == null || this.length() >= pos) {
            throw new IndexOutOfBoundsException("Position trop élevée ou liste vide !");
        }
        else {
            Cellule<Integer> temp = cellule;

            for (int i=0; i<pos; i++) {
                temp = temp.getSuivante();
            }

            temp.setValeur(valeur);
        }
    }

    public int get(int pos) {
        if(cellule == null || this.length() >= pos) {
           throw new IndexOutOfBoundsException("Position trop élevée ou file vide ! (>length)");
        }
        else {
            Cellule<Integer> temp = cellule;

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
            Cellule<Integer> temp = cellule;

            while(temp.getSuivante() != null) {
                temp = temp.getSuivante();
                cpt++;
            }

            return cpt;
        }
    }
}
