package org.example.StructureDonnees.File;

/**
 * Classe qui represente un element compose d'un identifiant et d'une valeur
 *
 * @see File
 */
public class Element {
    /** L'ID ou entier qui caracterise l'element */
    private int id;

    /** La valeur associee a l'ID */
    private int valeur;


    /**
     * Constructeur avec parametres
     *
     * @param id l'identifiant de l'element
     * @param valeur la valeur associee a l'ID
     */
    public Element(int id, int valeur) {
        this.id = id;
        this.valeur = valeur;
    }

    /**
     * Getter pour recuperer l'{@link Element#id}
     *
     * @return l'ID de l'element
     */
    public int getId() {
        return id;
    }

    /**
     * Getter pour recuperer la valeur de l'element
     *
     * @return la valeur de l'element
     */
    public int getValeur() {
        return valeur;
    }
}