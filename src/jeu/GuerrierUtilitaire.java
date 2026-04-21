package jeu;

import java.util.Random;

public class GuerrierUtilitaire {

    /**
     * Renvoie un nombre entier aléatoire entre 1 et 3
     * @return <code>1</code>,<code>2</code> ou <code>3</code>
     */
    public static int de3(){
        Random de3 = new Random();
        return de3.nextInt(3)+1;
    }

    /**
     * Lance un nombre de dé correspondant au paramètre et renvoie la somme de tout les lancés
     * @param nbLancers
     * @return <code>int</code> (somme de tout les lancés)
     */
    public static int de3(int nbLancers){
        int result = 0;

        for (int i = 0; i < nbLancers; i++)
            result += GuerrierUtilitaire.de3();

        return result;
    }

    /**
     * Affiche les attributs d'un {@link Guerrier} (<code>force</code> et <code>pointsDeVie</code>)
     * @param unite
     */
    public static void printUnite(Guerrier unite){
        if (unite.estBleu() || unite.estRouge()){
            System.out.println("Force : " + unite.getForce() +
                    ", Points de vie : " + unite.getPointsDeVie() +
                    ", Coût d'entrainement : " + unite.getRessourcesPourEntrainement() +
                    ", Couleur : " + unite.getCouleur());
        }else {
            System.out.println("Force : " + unite.getForce() +
                    ", Points de vie : " + unite.getPointsDeVie() +
                    ", Coût d'entrainement : " + unite.getRessourcesPourEntrainement());
        }
    }
}
