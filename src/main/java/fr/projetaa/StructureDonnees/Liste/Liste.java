package fr.projetaa.StructureDonnees.Liste;

/**
 * Classe qui represente une strucutre de donnees de type Liste chainee.
 *
 * @param <T> le type des donnees contenues dans la liste
 */
public class Liste<T> {

    /** La premiere cellule de la liste */
    private Cellule<T> cellule;

    /**
     * Methode pour ajouter une valeur dans la liste
     *
     * @param valeur la valeur a ajouter
     */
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

    /**
     * Methode pour modifier une valeur a un index precis de la liste
     *
     * @param pos l'index de la valeur a modifier
     * @param valeur la nouvelle valeur
     */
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

    /**
     * Methode pour recuperer une valeur a un index de la liste
     *
     * @param pos index de la valeur a recuperer
     * @return la valeur a l'index pos
     */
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

    /**
     * Methode qui renvoie la longueur de la liste
     *
     * @return le nombre de valeurs presentes dans la liste
     */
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

    /**
     * Methode pour determiner si la liste est vide ou non
     *
     * @return retourne Vrai si la liste est vide, Faux sinon
     */
    public boolean isEmpty() {
        return cellule == null;
    }

    /**
     * Methode pour retirer une valeur contenue dans la liste
     *
     * @param valeur la valeur a retirer (si elle est presente dans la liste)
     */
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
