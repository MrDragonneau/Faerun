package jeu;

import java.util.ArrayList;

public class Plateau {
    //attributs
    private int longueur;
    private ArrayList<Carreau> carreaux = new ArrayList<>();


    //constructeur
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

        for (int i = longueur-1; i >= 0; i--) {
            if (!carreaux.get(i).estChampDeBataille() && carreaux.get(i).estBleu()) {
                ArrayList<Guerrier> guerriersBleus = carreaux.get(i).retirerGuerriersBleus();
                if (i + 1 < longueur) {
                    carreaux.get(i + 1).ajoutGuerriersBleus(guerriersBleus);
                }

            }
        }

        for (int i = 0; i < longueur; i++) {
            //TODO les guerriers rouge n'avancent pas
            if (!carreaux.get(i).estChampDeBataille() && carreaux.get(i).estRouge()) {
                ArrayList<Guerrier> guerriersRouges = carreaux.get(i).retirerGuerriersRouges();
                if (i - 2 >= longueur) {
                    carreaux.get(i - 1).ajoutGuerriersRouges(guerriersRouges);
                }

            }

        }

    }


    public void lanceCombat() {
        for (int i = 0; i < longueur; i++) {
            if (carreaux.get(i).estChampDeBataille()){
                carreaux.get(i).lanceCombat();
            }

        }
    }


    public boolean estPartieTerminee() {
        return ( ( carreaux.getFirst().estRouge()&&!carreaux.getFirst().estBleu() ) ||
                ( carreaux.getLast().estBleu()&&!carreaux.getLast().estRouge() ) );
    }
}
