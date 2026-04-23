package jeu;

import jeu.enumeration.Couleur;
import jeu.enumeration.CouleurTexte;
import jeu.guerrier.*;
import jeu.plateau.Chateau;
import jeu.plateau.Plateau;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Application {
    public static Scanner lec = new Scanner(System.in);

    public static void main(String[] args) {

        //création du plateau d'une taille choisie par l'utilisateur comprise dans l'ensemble {5,10,15}
        System.out.print("Choisir la longueur du plateau. 5/10/15 ");
        int longueur = ApplicationUtilitaire.EntierSansCrash();
        Plateau plateau = new Plateau(longueur);

        //création de deux chateaux, un bleu et un rouge
        Chateau bleu = new Chateau(Couleur.BLEUE);
        Chateau rouge = new Chateau(Couleur.ROUGE);

        //création des deux équipes
        Guerrier g1 = new Nain();
        Guerrier g2 = new Nain();
        Guerrier g3 = new ChefNain();
        Guerrier g4 = new Elfe();
        Guerrier g5 = new Elfe();
        Guerrier g6 = new ChefElfe();
        List<Guerrier> guerriersBleus = Arrays.asList(g1,g2,g3,g4,g5,g6);
        for (int i = 0; i < guerriersBleus.size(); i++) {
            bleu.ajoutGuerrierNovice(guerriersBleus.get(i));
        }


        Guerrier g7 = new Nain();
        Guerrier g8 = new Nain();
        Guerrier g9 = new ChefNain();
        Guerrier g10 = new Elfe();
        Guerrier g11 = new Elfe();
        Guerrier g12 = new ChefElfe();
        List<Guerrier> guerriersRouge = Arrays.asList(g7,g8,g9,g10,g11,g12);
        for (int i = 0; i < guerriersRouge.size(); i++) {
            rouge.ajoutGuerrierNovice(guerriersRouge.get(i));
        }


        //initialisation de la partie
        int i = 0;
        System.out.print(CouleurTexte.SOULIGNER_BLANC + "##### DEBUT DE LA PARTIE #####" + CouleurTexte.BASE);
        while (!plateau.estPartieTerminee()){

            System.out.println(CouleurTexte.SOULIGNER_VERT + "\n\nTour " + (i+1) + CouleurTexte.BASE +
                    "\n" + bleu + "\n" + rouge);

            //affichage du plateau
            //1er ligne
            System.out.print("        |");
            for (int y = 0; y<longueur; y++){
                if (y<9) {
                    System.out.print(
                            "   C" + (y + 1) + "    |");
                }else {
                    System.out.print(
                            "   C" + (y + 1) + "   |");
                }
            }
            System.out.print("       ");
            //2eme ligne
            System.out.print(CouleurTexte.BLEU + "\n  BLEU  "+  CouleurTexte.BASE +"|");
            for (int y = 0; y<longueur; y++){
                if (plateau.getCarreaux().get(y).estBleu()) {
                    System.out.print(" " + plateau.getCarreaux().get(y).getGuerrierBleus().size() +CouleurTexte.BLEU+ " bleu  "+CouleurTexte.BASE+"|");
                }else if (plateau.getCarreaux().get(y).estRouge()){
                    System.out.print(" " + plateau.getCarreaux().get(y).getGuerrierRouges().size()+ CouleurTexte.ROUGE+" rouge "+CouleurTexte.BASE+"|");

                }else{
                    System.out.print("         |");
                }
            }
            System.out.print(CouleurTexte.ROUGE + " ROUGE " + CouleurTexte.BASE);

            //3eme ligne

            System.out.print("\n        |");
            for (int y = 0; y<longueur; y++){
                if (plateau.getCarreaux().get(y).estChampDeBataille()){
                    System.out.print(" " + plateau.getCarreaux().get(y).getGuerrierRouges().size()+ CouleurTexte.ROUGE+" rouge "+CouleurTexte.BASE+"|");
                }else{
                    System.out.print("         |");
                }
            }
            System.out.print("       ");

            //entrainement des guerriers novice
            if (!bleu.getGuerriersNovice().isEmpty() || !rouge.getGuerriersNovice().isEmpty()){
                plateau.ajoutGuerrier(bleu, bleu.entrainer());
                plateau.ajoutGuerrier(rouge, rouge.entrainer());
            }

            //déplacement des guerriers sur le plateau
            plateau.deplaceGuerriers();

            //lancement des combats sur les cases où cela est possible.
            plateau.lanceCombat();

            i++;
        }


        //fin de la partie
        System.out.print(CouleurTexte.SOULIGNER_BLANC + "\n\n ##### FIN DE LA PARTIE #####" + CouleurTexte.BASE);
        if (plateau.getGagnant() == Couleur.BLEUE){
            System.out.println(CouleurTexte.BLEU + "\nLes bleus ont remporté la victoire !!" + CouleurTexte.BASE);
        }else if (plateau.getGagnant() == Couleur.ROUGE){
            System.out.println(CouleurTexte.ROUGE + "\nLes \\033[0;31m rouges ont remporté la victoire !!" + CouleurTexte.BASE);
        }else{
            System.out.println("\nHow did we get here ??");
        }

    }
}
