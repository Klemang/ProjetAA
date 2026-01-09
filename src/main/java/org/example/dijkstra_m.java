package org.example;

import org.example.StructureDonnees.File.Element;
import org.example.StructureDonnees.Liste.Liste;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 * Classe qui represente le deuxieme programme du projet
 *
 * Ce programme effectue l'algorithme de Dijkstra par matrice
 */
public class dijkstra_m {

    private Liste<Integer> quantitesSommets;
    private Liste<Liste<Integer>> matriceCout;

    private int numSommetDepart;
    private int nbSommets;

    /**
     * Constructeur
     */
    public dijkstra_m(int numSommetDepart) {
        this.quantitesSommets = new Liste<>();
        this.matriceCout = new Liste<>();
        this.numSommetDepart = numSommetDepart;
    }


    /**
     * Point d'entree du programme
     *
     * @param args les arguments necessaires au programme :
     *                - 1er argument : l'emplacement du fichier texte dans lequel est contenue le graphe
     *                - 2e argument : le sommet de depart utilise pour l'algorithme
     *                - 3e argument (facultatif) : l'emplacement du fichier texte dans lequel sera ecrit le resultat
     *
     * @throws IOException Erreur en cas de lecture/ecriture impossible
     */
    public static void main(String[] args) throws IOException {
        if (args.length < 2) {
            System.out.println("Merci de saisir au minimum 2 arguments !");
            return;
        }

        String fichierEntree = args[0];
        int numSommetDepart = Integer.parseInt(args[1]);

        dijkstra_m algo = new dijkstra_m(numSommetDepart - 1);

        algo.chargerGraphe(fichierEntree);

        String fichierSortie = "";
        if(args.length >=3) {
            fichierSortie = args[2];
        }

        algo.run(fichierSortie);
    }


    /**
     * Methode pour recuperer le graphe depuis le fichier donne en parametre
     *
     * @param cheminFichier le chemin du fichier dans lequel est stocke le graphe
     */
    public void chargerGraphe(String cheminFichier) {
        try {
            File fichier = new File(cheminFichier);
            Scanner sc = new Scanner(fichier);

            this.nbSommets = sc.nextInt();


            // Initialisation listes
            for (int i = 0; i < nbSommets; i++) {
                this.quantitesSommets.add(0);
                this.matriceCout.add(new Liste<>());

                for(int j = 0; j < nbSommets; j++) {
                    if(i == j) {
                        this.matriceCout.get(i).add(0);
                    }
                    else {
                        this.matriceCout.get(i).add(Integer.MAX_VALUE);
                    }
                }
            }

            // Lecture du fichier
            for (int i = 0; i < nbSommets; i++) {
                if (!sc.hasNextInt()) break;

                int numSommet = sc.nextInt();

                int quantite = sc.nextInt();
                this.quantitesSommets.set(numSommet-1, quantite);

                while (sc.hasNextInt()) {
                    int numSommetVoisin = sc.nextInt();

                    if (numSommetVoisin == 0) {
                        break;
                    }

                    int cout = sc.nextInt();

                    this.matriceCout.get(numSommet-1).set(numSommetVoisin-1, cout);
                    this.matriceCout.get(numSommetVoisin-1).set(numSommet-1, cout);
                }
            }
            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("Erreur dans le chargement du graphe");
        }
    }


    /**
     * Methode principale qui lance l'algorithme et affiche ou enregistre le resultat
     *
     * @param fichierSortie emplacment du fichier dans lequel sera ecrit le resultat. Si le parametre est null ou vide, le resultat sera affiche dans la console
     * @throws IOException Erreur en cas d'ecriture impossible dans le fichier de sortie
     */
    public void run(String fichierSortie) throws IOException {

        // Initialisation distances et visites
        Liste<Integer> distances = new Liste<>();
        Liste<Boolean> visites = new Liste<>();
        Liste<Integer> predecesseur = new Liste<>();
        org.example.StructureDonnees.File.File fap = new org.example.StructureDonnees.File.File();

        for (int i = 0; i < nbSommets; i++) {
            if (i == numSommetDepart) {
                distances.add(0);
            } else {
                distances.add(Integer.MAX_VALUE);
            }
            visites.add(false);
            predecesseur.add(-1);

            fap.add(new Element(i, distances.get(i)));
        }


        long start = System.nanoTime();

        // Algo
        while(!fap.isEmpty()) {

            int numSommetMin = fap.pop().getId();


            if (visites.get(numSommetMin)) {
                continue;
            }

            visites.set(numSommetMin, true);

            // Modification des distances
            Liste<Integer> ligne = matriceCout.get(numSommetMin);

            for (int k = 0; k < ligne.length(); k++) {
                int cout = ligne.get(k);

                int numSommet = k;

                if (cout != Integer.MAX_VALUE && !visites.get(numSommet)
                        && distances.get(numSommetMin) != Integer.MAX_VALUE
                        && distances.get(numSommetMin) + cout < distances.get(numSommet)) {

                    distances.set(numSommet, distances.get(numSommetMin) + cout);
                    predecesseur.set(numSommet, numSommetMin);

                    fap.add(new Element(numSommet, distances.get(numSommetMin) + cout));
                }
            }
        }

        long end = System.nanoTime();

        // Regarde si le graphe est connexe
        boolean estConnexe = true;

        for(int l = 0; l < distances.length(); l++) {
            if(distances.get(l) == Integer.MAX_VALUE) {
                estConnexe = false;
                break;
            }
        }


        // Mise en forme resultat
        String resultat = "Sommet de départ : " + (numSommetDepart + 1) + "\n\n";

        if(estConnexe) {
            resultat += "LE GRAPHE EST CONNEXE ! \n\n";
        }
        else {
            resultat += "LE GRAPHE N'EST PAS CONNEXE ! \n\n";
        }

        for (int m = 0; m < nbSommets; m++) {
            int dist = distances.get(m);
            int pred = predecesseur.get(m) + 1;

            if(distances.get(m) == Integer.MAX_VALUE) {
                dist = -1;
            }
            if(dist == -1 || m == numSommetDepart) {
                pred = -1;
            }


            resultat += "- d(" + (numSommetDepart + 1) + ", " + (m+1) + ") = "
                    + dist + "  | pred = " + pred + "\n";
        }

        resultat += "\nTemps CPU : " + (end - start) + " ns";



        // Affichage
        if(fichierSortie == null || fichierSortie.isEmpty()) {
            System.out.println(resultat);
        }
        else {
            try {
                FileWriter file = new FileWriter(fichierSortie);

                file.write(resultat);

                file.close();

                System.out.println("Le résultat à été écrit dans le fichier de sortie !");
            } catch (IOException e) {
                throw new IOException("Impossible d'ecrire dans le fichier !");
            }
        }

    }

}
