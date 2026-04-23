package jeu.guerrier;

import jeu.*;
import jeu.enumeration.Couleur;
import jeu.plateau.Carreau;
import jeu.plateau.Chateau;

/**
 * Classe guerrier permettant des combats entre deux guerriers avec gestion des points de vie de la force.
 */

public abstract class Guerrier {

    //attributs

    //CONSTANTES
    private static final int FORCEBASE = 10;
    private static final int PVMAXBASE = 100;
    private static final int RESSOURCESBASE = 1;

    //variable
    private int pointsDeVie;
    private Chateau chateau;
    private Carreau carreau;



    //constructeurs
    /**
     * Constructeur de la classe {@link Guerrier}
     */
    public Guerrier(){
        pointsDeVie = 100;
    }



    //getters

    /**
     * Renvoie la force d'un {@link Guerrier}
     * @return <code>force</code>
     */
    public int getForce() {
        return FORCEBASE;
    }



    /**
     * Renvoie les points de vie d'un {@link Guerrier}
     * @return <code>pointsDeVie</code>
     */
    public int getPointsDeVie() {
        return pointsDeVie;
    }



    /**
     * Renvoie la quantité de ressources nécessaire pour entrainer un {@link Guerrier}
     * @return <code>RESSOURCESBASE</code>
     */
    public int getRessourcesPourEntrainement(){
        return RESSOURCESBASE;
    }



    /**
     * Renvoie la couleur du chateau auquel le {@link Guerrier} appartient
     * @return <code>couleur</code>
     */
    public Couleur getCouleur() throws CouleurException {
        if (chateau == null) {
            throw new CouleurException("Le guerrier ne fait pas parti d'un chateau");
        } else {
            return chateau.getCouleur();
        }
    }



    //setters

    /**
     * Attribuer le paramètre pointsDeVie a la variable pointsDeVie d'un {@link Guerrier}, si la
     * variable passée en paramètre est supérieure à la limite max de point de vie alors l'attribut
     * poinDeVie seras égale à la limite max
     * @param pointsDeVie
     */
    private void setPointsDeVie(int pointsDeVie) {
        if (pointsDeVie <= PVMAXBASE){
            this.pointsDeVie = pointsDeVie;
        }else {
            this.pointsDeVie = PVMAXBASE;
        }
    }



    /**
     * Attribuer le paramètre chateau a la variable chateau d'un {@link Guerrier}
     * @param chateau
     */
    public void setChateau(Chateau chateau){
        this.chateau = chateau;
    }

    /**
     * Attribuer le paramètre carreau a la variable carreau d'un {@link Guerrier}
     * @param carreau
     */
    public void setCarreau(Carreau carreau) {
        this.carreau = carreau;
    }


    //autres méthodes

    /**
     * Renvoie true si les points de vie du {@link Guerrier} sont supérieurs à 0, false si les points de vie sont égaux ou inférieurs à 0.
     * @return pointsDeVie>0 (<code>true</code> ou <code>false</code>)
     */
    public boolean estVivant(){
        return getPointsDeVie()>0;
    }



    /**
     * Renvoie true si la couleur du chateau auquel le {@link Guerrier} appartient est bleue, false dans tous les autres cas
     * @return getCouleur() == Couleur.BLEUE (<code>true</code> ou <code>false</code>)
     */
    public boolean estBleu(){
        if (chateau != null)
            return getCouleur() == Couleur.BLEUE;
        else
            return false;
    }



    /**
     * Renvoie true si la couleur du chateau auquel le {@link Guerrier} appartient est rouge, false dans tous les autres cas
     * @return getCouleur() == Couleur.ROUGE (<code>true</code> ou <code>false</code>)
     */
    public boolean estRouge(){
        if (chateau != null)
            return getCouleur() == Couleur.ROUGE;
        else
            return false;
    }



    /**
     * Permet à un {@link Guerrier} d'attaquer le {@link Guerrier} en paramètre, le {@link Guerrier} en paramètre subit les dégâts
     * @param autreGuerrier
     */
    public void attaquer(Guerrier autreGuerrier){
        //Appel de la fonction subirDegats sur le Guerrier passé en paramètre avec un de3 de force
        // (on lance x fois un dé à trois faces, x étant la valeur de la force du guerrier)
        autreGuerrier.subirDegats(GuerrierUtilitaire.de3(getForce()));
    }



    /**
     * Permet à un {@link Guerrier} de subir des dégâts, set la variable <code>pointsDeVie</code> à 0 si les dégâts subits sont supérieurs aux points de vie
     * @param degats
     */
    protected void subirDegats(int degats){
        //Si les dégâts sont supérieurs aux points de vie alors les points de vie sont mis à 0 (pour éviter les valeurs négatives).
        //Sinon, on soustrait les dégâts aux points de vie.
        if ((getPointsDeVie()-degats)<=0)
            setPointsDeVie(0);
        else
            setPointsDeVie(getPointsDeVie()-degats);
    }

}
