package jeu.plateau;

import jeu.enumeration.Couleur;
import jeu.guerrier.Guerrier;

import java.util.ArrayList;

/**
 * Classe plateau permettant de lier différentes cases entre elles
 */
public class Plateau {
    //attributs
    private int longueur;
    private ArrayList<Carreau> carreaux = new ArrayList<>();


    //constructeur
    /**
     * Constructeur de la classe {@link Plateau}
     */
    public Plateau(int longueur) {
        this.longueur = longueur;
        for (int i = 0; i < longueur; i++) {
            carreaux.add(new Carreau());
        }
    }


    //getters
    public Couleur getGagnant() {
        if (carreaux.getFirst().estRouge()&&!carreaux.getFirst().estBleu()){
            return Couleur.ROUGE;
        }
        else if ( carreaux.getLast().estBleu()&&!carreaux.getLast().estRouge())
            return Couleur.BLEUE;
        else
            return null;
    }

    /**
     * Renvoie la liste des carreaux composant le plateau
     *
     * @return <code>carreaux</code> ({@link ArrayList}<{@link Carreau}>)
     */
    public ArrayList<Carreau> getCarreaux() {
        return carreaux;
    }

    /**
     * Renvoie le premier carreau de la liste (l'endroit où les bleus commencent)
     *
     * @return <code>carreaux.getFirst()</code>
     */
    private Carreau getDepartBleu() {
        return carreaux.getFirst();
    }

    /**
     * Renvoie le dernier carreau de la liste (l'endroit où les rouges commencent)
     *
     * @return <code>carreaux.getLast()</code>
     */
    private Carreau getDepartRouge() {
        return carreaux.getLast();
    }


    //autres méthodes

    /**
     * Fonction permettant d'ajouter une liste de guerrier au plateau, ils seront alors placé sur la case de départ du
     * château passé en paramètre.
     *
     * @param chateau   {@link Chateau}
     * @param guerriers {@link ArrayList}<{@link Guerrier}>
     */
    public void ajoutGuerrier(Chateau chateau, ArrayList<Guerrier> guerriers) {
        if (chateau.estBleu()) {
            getDepartBleu().ajoutGuerriersBleus(guerriers);
        } else if (chateau.estRouge()) {
            getDepartRouge().ajoutGuerriersRouges(guerriers);
        }
    }

    /**
     * Deplace tous les guerriers présents sur le plateau d'une case (si possible). Les guerriers bleus se
     * déplacent vers la droite tandis que les rouges vers la gauche. Si deux guerriers de couleur différente
     * se retrouvent sur la même case alors, ils n'avancent pas sur la case suivante.
     */
    public void deplaceGuerriers() {

        //Faire avancer les guerriers bleus
        for (int i = longueur-1; i >= 0; i--) {//parcours inversé pour éviter de déplacer un guerrier devant la boucle
            if (!carreaux.get(i).estChampDeBataille() && carreaux.get(i).estBleu()) {
                //verification, si la case est un champ de bataille alors personne n'avance,
                // de même si la case n'est pas bleue
                ArrayList<Guerrier> guerriersBleus = carreaux.get(i).retirerGuerriersBleus();
                if (i + 1 < longueur) {
                    carreaux.get(i + 1).ajoutGuerriersBleus(guerriersBleus);
                }

            }
        }

        //Faire avancer les guerriers rouges
        for (int i = 0; i < longueur; i++) {//parcours normal pour éviter de déplacer un guerrier devant la boucle
            if (!carreaux.get(i).estChampDeBataille() && carreaux.get(i).estRouge()) {
                //verification, si la case est un champ de bataille alors personne n'avance,
                // de même si la case n'est pas rouge
                ArrayList<Guerrier> guerriersRouges = carreaux.get(i).retirerGuerriersRouges();
                if (i - 1 >= 0) {
                    carreaux.get(i - 1).ajoutGuerriersRouges(guerriersRouges);
                }

            }

        }

    }


    /**
     * Scanne le plateau et déclanche un combat sur tous les carreaux
     * ou des {@link Guerrier} bleu ET rouge se trouvent
     */
    public void lanceCombat() {
        for (int i = 0; i < longueur; i++) {//parcours complet de toutes les cases,
            // si une case est un champ de bataille, alors on y lance un combat
            if (carreaux.get(i).estChampDeBataille()){
                carreaux.get(i).lanceCombat();
            }

        }
    }


    /**
     * Renvoie <code>true</code> si la partie est terminée <code>false</code> sinon
     * @return <code>true</code> ou <code>false</code>
     */
    public boolean estPartieTerminee() {
        return ( ( carreaux.getFirst().estRouge()&&!carreaux.getFirst().estBleu() ) ||
                ( carreaux.getLast().estBleu()&&!carreaux.getLast().estRouge() ) );
    }
}
