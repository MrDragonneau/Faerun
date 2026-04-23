package jeu.plateau;

import jeu.enumeration.Couleur;
import jeu.guerrier.Guerrier;

import java.util.ArrayList;

/**
 * Classe Chateau permettant à des guerriers d'être attribués à un chateau, un chateau à une couleur et
 * peut entrainer des guerriers à partir d'une liste de guerriers novice
 */
public class Chateau {



    //attributs

    //CONSTANTES
    private static final int RESSOURCESINITIAL = 3;
    private static final int RESSOURCESAJOUTEEPARTOUR = 1;

    //variables
    private int ressources;
    private Couleur couleur;
    private ArrayList<Guerrier> guerriersNovice = new ArrayList<Guerrier>();


    //Constructeur
    /**
     * Constructeur de la classe {@link Chateau}
     */
    public Chateau(Couleur couleur) {
        this.couleur = couleur;
        ressources = RESSOURCESINITIAL;
    }



    //getters

    /**
     * Renvoie la liste des guerriers novice
     * @return guerriersNovice
     */
    public ArrayList<Guerrier> getGuerriersNovice(){
        return guerriersNovice;
    }

    /**
     * Renvoie la couleur du chateau
     * @return couleur
     */
    public Couleur getCouleur() {
        return couleur;
    }


    //Autres méthodes

    /**
     * Permet d'ajouter le {@link Guerrier} en paramètre à la liste des <code>guerriersNovice</code>
     * @param guerrier
     */
    public void ajoutGuerrierNovice(Guerrier guerrier){
        guerriersNovice.add(guerrier);
        guerrier.setChateau(this);
    }


    /**
     * Fonction permettant d'entrainer les {@link Guerrier} actuellement present
     * dans la liste <code>guerriersNovice</code> en fonction des ressources
     * disponibles dans le château et du coût d'entrainement. Renvoie une liste des
     * {@link Guerrier} entrainés.
     * @return
     */
    public ArrayList<Guerrier> entrainer(){

        //déclarations variables locales
        ArrayList<Guerrier> guerriersNovice = getGuerriersNovice(); //on attribue une variable locale
        // guerrierNovice puisque sinon on affecterait la taille de la liste pendant la boucle if et
        // la logique ne fonctionnerait plus
        ArrayList<Guerrier> entrainer = new ArrayList<>();

        //Pour la taille de la liste guerriersNovice, si les ressources du chateau sont supérieurs ou égales
        //aux ressources nécessaires à l'entrainement du guerrier courant alors on ajoute le guerrier à la
        //liste des guerriers entrainés et on le supprime de la liste locale guerrier novice
        for (int i = 0; i < getGuerriersNovice().size(); i++) {
            if (guerriersNovice.get(i).getRessourcesPourEntrainement() <= ressources){
                entrainer.add(guerriersNovice.get(i));
                ressources -= guerriersNovice.get(i).getRessourcesPourEntrainement();
                guerriersNovice.remove(i);
            }
        }
        //On incrémente les ressources (puisque un tour s'est écoulé). On entraine une fois par tour)
        incrementerRessources();
        //On attribue la nouvelle liste de guerrier novices sans les guerriers entrainés
        this.guerriersNovice = guerriersNovice;
        //On renvoie la liste des guerriers entrainés
        return entrainer;
    }

    /**
     * Augmente les ressources du château de RESSOURCESAJOUTEEPARTOUR.
     */
    private void incrementerRessources(){
        ressources += RESSOURCESAJOUTEEPARTOUR;
    }

    /**
     * Renvoie true si la couleur du chateau bleue,
     * false dans tous les autres cas
     * @return couleur() == Couleur.BLEUE (<code>true</code> ou <code>false</code>)
     */
    public boolean estBleu(){
        return couleur == Couleur.BLEUE;
    }

    /**
     * Renvoie true si la couleur du chateau rouge,
     * false dans tous les autres cas
     * @return couleur() == Couleur.ROUGE (<code>true</code> ou <code>false</code>)
     */
    public boolean estRouge(){
        return couleur == Couleur.ROUGE;
    }


    @Override
    /**
     * Réécriture de la fonction toString(), un chateau renvoie maintenant ses informations
     * @return  "Chateau " + couleur +
     *                 ", contient " + ressources + " ressources et "
     *                 + guerriersNovice.size() + " guerriers novice" <code>String</code>
     */
    public String toString() {
        return "Chateau " + couleur +
                ", contient " + ressources + " ressources et "
                + guerriersNovice.size() + " guerriers novice";
    }
}
