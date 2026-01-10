package fr.projetaa.StructureDonnees;

import fr.projetaa.dijkstra_l;

/**
 * Classe qui represente un arc.
 * Utilisee notamment pour la liste d'adjacence du premier programme
 *
 * @see dijkstra_l
 */
public class Arc {
    /** Le numero du sommet de destination de l'arc */
    private int numSommetDest;

    /** Le cout de l'arc */
    private int cout;


    /**
     * Constructeur avec parametres
     *
     * @param sommetDest numero du sommet de destination de l'arc
     * @param cout le cout de l'arc
     */
    public Arc(int sommetDest, int cout) {
        this.numSommetDest = sommetDest;
        this.cout = cout;
    }

    /**
     * Getter pour recuperer le numero du sommet de destination de l'arc
     *
     * @return le numero du sommet de destination
     */
    public int getNumSommetDest() {
        return numSommetDest;
    }

    /**
     * Setter qui permet de modifier le numero du sommet de destination de l'arc
     *
     * @param numSommetDest le nouveau numero du sommet de destination
     */
    public void setNumSommetDest(int numSommetDest) {
        this.numSommetDest = numSommetDest;
    }

    /**
     * Getter pour recuperer le cout de l'arc
     *
     * @return le cout de l'arc
     */
    public int getCout() {
        return cout;
    }

    /**
     * Setter qui permet de modifier le cout de l'arc
     *
     * @param cout le nouveau cout de l'arc
     */
    public void setCout(int cout) {
        this.cout = cout;
    }
}
