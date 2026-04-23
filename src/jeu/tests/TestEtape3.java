package jeu.tests;

import jeu.enumeration.Couleur;
import jeu.guerrier.*;
import jeu.plateau.Chateau;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Classe de test
 */
public class TestEtape3 {
    public static void main(String[] args) {
        //déclaration de deux châteaux
        System.out.println("---------------Déclaration des châteaux---------------");
        Chateau bleu = new Chateau(Couleur.BLEUE);
        System.out.println("Un chateau de couleur " + bleu.getCouleur() + " à été créé!");
        Chateau rouge = new Chateau(Couleur.ROUGE);
        System.out.println("Un chateau de couleur " + rouge.getCouleur() + " à été créé!");
        System.out.println("");

        //déclaration de 10 guerriers
        System.out.println("\n---------------Déclaration des guerriers---------------");

        Guerrier g1 = new Nain();
        Guerrier g2 = new Nain();
        Guerrier g3 = new ChefNain();
        Guerrier g4 = new Nain();
        Guerrier g5 = new Nain();

        Guerrier g6 = new Elfe();
        Guerrier g7 = new Elfe();
        Guerrier g8 = new ChefElfe();
        Guerrier g9 = new Elfe();
        Guerrier g10 = new Elfe();


        List<Guerrier> guerriers = Arrays.asList(g1,g2,g3,g4,g5,g6,g7,g8,g9,g10);

        for (int i = 0; i < guerriers.size(); i++) {
            System.out.print("g" + (i+1) + " => ");
            GuerrierUtilitaire.printUnite(guerriers.get(i));
        }


        //remplissage des châteaux avec des guerriers
        System.out.println("\n---------------Remplissage des châteaux---------------");
        bleu.ajoutGuerrierNovice(g1);
        bleu.ajoutGuerrierNovice(g2);
        bleu.ajoutGuerrierNovice(g3);
        bleu.ajoutGuerrierNovice(g4);
        bleu.ajoutGuerrierNovice(g5);

        rouge.ajoutGuerrierNovice(g6);
        rouge.ajoutGuerrierNovice(g7);
        rouge.ajoutGuerrierNovice(g8);
        rouge.ajoutGuerrierNovice(g9);
        rouge.ajoutGuerrierNovice(g10);

        for (int i = 0; i < guerriers.size(); i++) {
            System.out.print("g" + (i+1) + " => ");
            GuerrierUtilitaire.printUnite(guerriers.get(i));
        }

        //initialisation d'un tour
        ArrayList<Guerrier> guerriersBleu = new ArrayList<>();
        ArrayList<Guerrier> guerriersRouge = new ArrayList<>();

        for (int i = 0; !bleu.getGuerriersNovice().isEmpty() || !rouge.getGuerriersNovice().isEmpty(); i++) {

            System.out.println("\nTour " + (i+1));
            guerriersBleu.addAll(bleu.entrainer());
            guerriersRouge.addAll(rouge.entrainer());



            System.out.println("*****ÉQUIPE BLEUE*****");
            for (int y =0; y < guerriersBleu.size(); y++){
                GuerrierUtilitaire.printUnite(guerriersBleu.get(y));
            }


            System.out.println("*****ÉQUIPE ROUGE*****");
            for (int y =0; y < guerriersRouge.size(); y++){
                GuerrierUtilitaire.printUnite(guerriersRouge.get(y));
            }


        }

    }
}
