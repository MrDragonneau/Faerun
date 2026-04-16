package jeu;

import java.util.ArrayList;
import java.util.Collection;

public class Chateau {



    //attributs

    //CONSTANTES
    private static final int RESSOURCESINITIAL = 3;
    private static final int RESSOURCESAJOUTEEPARTOUR = 1;

    //variables
    private int ressources;
    private Couleur couleur;
    private Collection<Guerrier> guerriersNovice = new ArrayList<Guerrier>();


    //Constructeur

    public Chateau(Couleur couleur) {
        this.couleur = couleur;
    }



    //getters

    public Collection<Guerrier> getGuerriersNovice(){
        return guerriersNovice;
    }



    //Autres méthodes

    public void ajoutGuerrierNovice(Guerrier guerrier){
        guerriersNovice.add(guerrier);
    }



    public Collection<Guerrier> entrainer(){

    }


}
