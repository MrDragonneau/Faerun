package jeu;

import tp3.etudiant.GuerrierUtilitaire;

public class TestGuerrier {
    public static void main(String[] args) {
        Guerrier g1 = new Guerrier();
        Guerrier g2 = new Guerrier();

        g1.attaquer(g2);
        System.out.println("g1.attaquer(g2);");
        GuerrierUtilitaire.printUnite(g2);

        System.out.println("boucle");
        while (g1.estVivant() && g2.estVivant()) {
            g1.attaquer(g2);
            System.out.print("g1 ==> ");
            GuerrierUtilitaire.printUnite(g2);
            g2.attaquer(g1);
            System.out.print("g2 ==> ");
            GuerrierUtilitaire.printUnite(g1);
        }
    }
}
