package jeu.plateau;

import jeu.CouleurException;
import jeu.enumeration.Couleur;
import jeu.guerrier.Guerrier;

import java.util.ArrayList;

/**
 * Classe carreaux permettant à des guerriers de se battre sur un carreau.
 * Chaque carreau comprend une liste de {@link Guerrier} bleus et une liste de {@link Guerrier} rouges.
 */
public class Carreau {

    //attributs
    ArrayList<Guerrier> guerriersBleus;
    ArrayList<Guerrier> guerriersRouges;

    //constructeur

    /**
     * Constructeur de la classe {@link Carreau}
     */
    public Carreau(){
        this.guerriersBleus = new ArrayList<>();
        this.guerriersRouges = new ArrayList<>();
    }


    //getters

    /**
     * Renvoie la liste des {@link Guerrier} bleus présents sur le carreau
     * @return <code>guerriersBleus</code> ({@link ArrayList}<{@link Guerrier}>)
     */
    public ArrayList<Guerrier> getGuerrierBleus(){
        return guerriersBleus;
    }

    /**
     * Renvoie la liste des {@link Guerrier} rouges présents sur le carreau
     * @return <code>guerriersRouges</code> ({@link ArrayList}<{@link Guerrier}>)
     */
    public ArrayList<Guerrier> getGuerrierRouges(){
        return guerriersRouges;
    }

    //autres méthodes
    /**
     * Ajoute les guerriers bleus contenus dans la liste de {@link Guerrier} passé en paramètre à
     * la liste des {@link Guerrier} bleus présents sur le carreau
     * @param guerriersBleus ({@link ArrayList}<{@link Guerrier}>)
     */
    public void ajoutGuerriersBleus(ArrayList<Guerrier> guerriersBleus){
        for (int i = 0; i < guerriersBleus.size(); i++) {
            try{
            if (guerriersBleus.get(i).getCouleur() == Couleur.BLEUE){
                    this.guerriersBleus.add(guerriersBleus.get(i));
                }}catch (CouleurException ignored){}
        }
    }

    /**
     * Ajoute les guerriers rouges contenus dans la liste de {@link Guerrier} passé en paramètre à
     * la liste des {@link Guerrier} rouges présents sur le carreau
     * @param guerriersRouges ({@link ArrayList}<{@link Guerrier}>)
     */
    public void ajoutGuerriersRouges(ArrayList<Guerrier> guerriersRouges){
        for (int i = 0; i < guerriersRouges.size(); i++) {
            try{
            if (guerriersRouges.get(i).getCouleur() == Couleur.ROUGE){
                this.guerriersRouges.add(guerriersRouges.get(i));
            }}catch (CouleurException ignored){}
        }
    }

    /**
     *  Retire les guerriers bleus contenus sur le carreau et renvoie
     *      * la liste des {@link Guerrier} rouges précédemment présents sur le carreau
     */
    public ArrayList<Guerrier> retirerGuerriersBleus(){
        ArrayList<Guerrier> guerriersRetires = new ArrayList<>(guerriersBleus);
        guerriersBleus.clear();
        return guerriersRetires;
    }

    /**
     * Retire les guerriers rouges contenus sur le carreau et renvoie
     * la liste des {@link Guerrier} rouges précédemment présents sur le carreau
     *
     */
    public ArrayList<Guerrier> retirerGuerriersRouges(){
        ArrayList<Guerrier> guerriersRetires = new ArrayList<>(guerriersRouges);
        guerriersRouges.clear();
        return guerriersRetires;
    }

    /**
     * Retire le {@link Guerrier} passé en paramètre à la liste des {@link Guerrier} de la case
     * @param guerrier
     */
    public void supprimerGuerrier(Guerrier guerrier){
        try{
            if (guerrier.getCouleur()==Couleur.ROUGE) {
                guerriersRouges.remove(guerrier);
            }else {
                guerriersBleus.remove(guerrier);
            }
        }catch (CouleurException ignored){}

    }

    /**
     * Renvoie true si des {@link Guerrier} rouge sont présents sur la case, false dans tous les autres cas
     * @return !guerriersRouges.isEmpty() (<code>true</code> ou <code>false</code>)
     */
    public boolean estRouge(){
        return !guerriersRouges.isEmpty();
    }

    /**
     * Renvoie true si des {@link Guerrier} bleu sont présents sur la case, false dans tous les autres cas
     * @return !guerriersBleus.isEmpty() (<code>true</code> ou <code>false</code>)
     */
    public boolean estBleu(){
        return !guerriersBleus.isEmpty();
    }

    /**
     * Renvoie true si des {@link Guerrier} rouge et des {@link Guerrier} bleu sont présents sur la case,
     * false dans tous les autres cas
     * @return estBleu()&&estRouge() (<code>true</code> ou <code>false</code>)
     */
    public boolean estChampDeBataille(){
        return estBleu()&&estRouge();
    }


    /**
     * Permet aux listes de {@link Guerrier} présent sur le carreau de se battre
     */
    public void lanceCombat(){
            //parcourir une fois la liste bleue, pour chaque guerrier, attaquer le premier guerrier de la liste rouge
            //si l'un des guerriers n'a plus de vie, il est supprimé de la liste de laquelle il faisait partie.
            for (int i = 0; i < guerriersBleus.size(); i++) {
                if (!guerriersRouges.isEmpty()) {
                    guerriersBleus.get(i).attaquer(guerriersRouges.getFirst());
                    if (!guerriersRouges.getFirst().estVivant()) {
                        guerriersRouges.remove(guerriersRouges.getFirst());
                    }
                }
            }
            //parcourir une fois la liste rouge, pour chaque guerrier, attaquer le premier guerrier de la liste bleue
            //si l'un des guerriers n'a plus de vie, il est supprimé de la liste de laquelle il faisait partie.
            for (int i = 0; i < guerriersRouges.size(); i++) {
                if (!guerriersBleus.isEmpty()) {
                    guerriersRouges.get(i).attaquer(guerriersBleus.getFirst());
                    if (!guerriersBleus.getFirst().estVivant()) {
                        guerriersBleus.remove(guerriersBleus.getFirst());
                    }
                }
            }
    }


}
