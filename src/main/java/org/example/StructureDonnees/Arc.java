package org.example.StructureDonnees;

public class Arc {
    private int numSommetDest;
    private int cout;

    public Arc(int sommetDest, int cout) {
        this.numSommetDest = sommetDest;
        this.cout = cout;
    }

    public int getNumSommetDest() {
        return numSommetDest;
    }

    public void setNumSommetDest(int numSommetDest) {
        this.numSommetDest = numSommetDest;
    }

    public int getCout() {
        return cout;
    }

    public void setCout(int cout) {
        this.cout = cout;
    }
}
