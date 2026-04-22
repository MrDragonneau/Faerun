package jeu;

import java.util.ArrayList;

public class Carreau {

    //attributs
    ArrayList<Guerrier> guerriersBleus = new ArrayList<>();
    ArrayList<Guerrier> guerriersRouges = new ArrayList<>();

    //constructeur
    public Carreau(){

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
     * Ajoute les guerriers bleus de la liste de {@link Guerrier} passé en paramètre à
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
     * Ajoute les guerriers rouges de la liste de {@link Guerrier} passé en paramètre à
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


    public void retirerGuerriersBleus(ArrayList<Guerrier> guerriersARetirer){
        for (int i = 0; i < guerriersARetirer.size(); i++) {
            try{
                if (guerriersARetirer.get(i).getCouleur() == Couleur.BLEUE){
                    this.guerriersBleus.remove(guerriersARetirer.get(i));
                }}catch (CouleurException ignored){}
        }
    }


    public void retirerGuerriersRouges(ArrayList<Guerrier> guerriersARetirer){
        for (int i = 0; i < guerriersARetirer.size(); i++) {
            try{
                if (guerriersARetirer.get(i).getCouleur() == Couleur.ROUGE){
                    this.guerriersBleus.remove(guerriersARetirer.get(i));
                }}catch (CouleurException ignored){}
        }
    }


    public void supprimerGuerrier(Guerrier guerrier){

    }

    public void estRouge(){

    }


    public void estBleu(){

    }


    public void estChampDeBataille(){

    }


    public void lanceCombat(){

    }


}
