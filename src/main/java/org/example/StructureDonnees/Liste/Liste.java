package org.example.StructureDonnees.Liste;

public class Liste<T> {

    private Cellule<T> cellule;


    public void add(T valeur) {
        if(cellule == null) {
            cellule = new Cellule<>(valeur);
        }
        else {
            Cellule<T> temp = cellule;

            while (temp.getSuivante() != null) {
                temp = temp.getSuivante();
            }

            temp.setSuivante(new Cellule<>(valeur));
        }
    }

    public void set(int pos, T valeur) {
        if(cellule == null || pos >= this.length() || pos < 0) {
            throw new IndexOutOfBoundsException("Position trop élevée ou liste vide !");
        }
        else {
            Cellule<T> temp = cellule;

            for (int i=0; i<pos; i++) {
                temp = temp.getSuivante();
            }

            temp.setValeur(valeur);
        }
    }

    public T get(int pos) {
        if(cellule == null) {
            return null;
        }
        else if(pos >= this.length()) {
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

    public boolean isEmpty() {
        return cellule == null;
    }

    public void remove(T valeur) {
        if(cellule != null) {
            Cellule<T> temp = cellule;

            if(temp.getValeur() == valeur) {
                cellule = cellule.getSuivante();
            }
            else {
                while (temp.getSuivante() != null) {
                    if (temp.getSuivante().getValeur() == valeur) {
                        temp.setSuivante(temp.getSuivante().getSuivante());
                        return;
                    }

                    temp = temp.getSuivante();
                }
            }
        }
    }
}
