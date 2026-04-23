package jeu.tests;

import jeu.guerrier.Elfe;
import jeu.guerrier.Guerrier;
import jeu.guerrier.GuerrierUtilitaire;
import jeu.guerrier.Nain;

/**
 * Classe de test
 */
public class TestGuerrier {
    public static void main(String[] args) {
        Guerrier n1 = new Nain();
        Guerrier e1 = new Elfe();

        n1.attaquer(e1);
        System.out.println("n1.attaquer(e1);");
        GuerrierUtilitaire.printUnite(e1);

        System.out.println("boucle");
        while (n1.estVivant() && e1.estVivant()) {
            n1.attaquer(e1);
            System.out.print("n1 ==> ");
            GuerrierUtilitaire.printUnite(e1);
            e1.attaquer(n1);
            System.out.print("e1 ==> ");
            GuerrierUtilitaire.printUnite(n1);
        }
    }
}
