package org.example;

import org.example.StructureDonnees.Arc;
import org.example.StructureDonnees.File.Element;
import org.example.StructureDonnees.Liste.Liste;
import org.example.StructureDonnees.Province;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 * Classe qui represente le troisieme programme du projet
 *
 * Ce programme effectue l'algorithme de Dijkstra qui simule le reseau routier d'un pays
 */
public class calculProvinces {


    private Liste<Integer> quantitesSommets;
    private Liste<Liste<Arc>> adjacences;

    private static int dMax;
    private static int popMax;

    private int nbSommets;

    /**
     * Constructeur
     */
    public calculProvinces() {
        this.quantitesSommets = new Liste<>();
        this.adjacences = new Liste<>();
    }


    /**
     * Point d'entree du programme
     *
     * @param args les arguments necessaires au programme :
     *                - 1er argument : l'emplacement du fichier texte dans lequel est contenue le graphe
     *                - 2e argument : la distance maximale des provinces
     *                - 3e argument : la population maximale d'une province
     *                - 4e argument (facultatif) : l'emplacement du fichier texte dans lequel sera ecrit le resultat
     *
     * @throws IOException Erreur en cas de lecture/ecriture impossible
     */
    public static void main(String[] args) throws IOException {
        if (args.length < 2) {
            System.out.println("Merci de saisir au minimum 3 arguments !");
            return;
        }

        String fichierEntree = args[0];

        dMax = Integer.parseInt(args[1]);
        popMax = Integer.parseInt(args[2]);

        calculProvinces algo = new calculProvinces();

        algo.chargerGraphe(fichierEntree);


        String fichierSortie = "";
        if(args.length >=4) {
            fichierSortie = args[3];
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
                this.adjacences.add(new Liste<>());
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

                    this.adjacences.get(numSommet-1).add(new Arc(numSommetVoisin, cout));
                    this.adjacences.get(numSommetVoisin-1).add(new Arc(numSommet, cout));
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
        Liste<Province> provinces = new Liste<>();

        Liste<Integer> villesNonLiees = new Liste<>();

        for(int i = 0; i < nbSommets; i++) {
            villesNonLiees.add(i);
        }


        long start = System.nanoTime();

        while(!villesNonLiees.isEmpty()) {
            int numSommetDepart = villesNonLiees.get(0);
            villesNonLiees.remove(numSommetDepart);

            // Initialisation distances et visites
            Liste<Integer> distances = new Liste<>();
            Liste<Boolean> visites = new Liste<>();
            org.example.StructureDonnees.File.File fap = new org.example.StructureDonnees.File.File();

            for (int i = 0; i < nbSommets; i++) {
                if (i == numSommetDepart) {
                    distances.add(0);
                } else {
                    distances.add(Integer.MAX_VALUE);
                }
                visites.add(false);

                fap.add(new Element(i, distances.get(i)));
            }


            // Algo
            while(!fap.isEmpty()) {

                int numSommetMin = fap.pop().getId();


                if (visites.get(numSommetMin)) {
                    continue;
                }

                visites.set(numSommetMin, true);


                // Modification des distances
                Liste<Arc> arcs = adjacences.get(numSommetMin);

                for (int k = 0; k < arcs.length(); k++) {
                    Arc arc = arcs.get(k);

                    int numSommet = arc.getNumSommetDest() - 1;
                    int cout = arc.getCout();

                    if (!visites.get(numSommet)
                            && distances.get(numSommetMin) != Integer.MAX_VALUE
                            && distances.get(numSommetMin) + cout < distances.get(numSommet)) {

                        distances.set(numSommet, distances.get(numSommetMin) + cout);

                        fap.add(new Element(numSommet, distances.get(numSommetMin) + cout));
                    }
                }
            }

            org.example.StructureDonnees.File.File fileDist = new org.example.StructureDonnees.File.File();
            for(int l = 0; l < villesNonLiees.length(); l++) {
                int numVille = villesNonLiees.get(l);

                if(numVille != numSommetDepart) {
                    fileDist.add(new Element(numVille, distances.get(numVille)));
                }
            }


            // Recuperer villes en fonction de dMax et popMax
            int population = quantitesSommets.get(numSommetDepart);
            Province province = new Province(numSommetDepart, population);

            if(population < popMax) {
                while(!fileDist.isEmpty()) {
                    Element ville = fileDist.pop();
                    int pop = quantitesSommets.get(ville.getId());
                    if (ville.getValeur() <= dMax && (pop + population) <= popMax) {
                        province.addVille(ville.getId(), ville.getValeur(), pop);
                        villesNonLiees.remove(ville.getId());

                        population += pop;
                    }
                }
            }

            provinces.add(province);
        }


        long end = System.nanoTime();



        // Mise en forme resultat
        String resultat = "";
        for(int i = 0; i<provinces.length(); i++) {
            Province prov = provinces.get(i);

            resultat += "PROVINCE DE CAPTIALE " + (prov.getCapitale() + 1) +
                    " POPULATION " + prov.getPopulation() + "\n";

            Liste<Integer> villes = prov.getVilles();
            Liste<Integer> distVilles = prov.getDistances();
            for (int j = 0; j < villes.length(); j++) {
                 resultat += "  VILLE " + (villes.get(j) + 1) + " DISTANCE CAIPTALE "
                         + distVilles.get(j) + "\n";
            }

            resultat += "------------------------------------------\n";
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
