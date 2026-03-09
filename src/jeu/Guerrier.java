package jeu;
import tp3.etudiant.GuerrierUtilitaire;

/**
 * Classe guerrier permettant des combats entre 2 guerriers avec gestion des points de vie de la force.
 */

public class Guerrier {
    //attributs
    private int force;
    private int pointsDeVie;

    //constructeurs
    public Guerrier(){
        force = 10;
        pointsDeVie = 100;
    }


    //getters
    /**
     * Renvoie la force d'un guerrier
     * @return <code>force</code>
     */
    public int getForce() {return force;}

    /**
     * Renvoie les points de vie d'un guerrier
     * @return <code>pointsDeVie</code>
     */
    public int getPointsDeVie() {return pointsDeVie;}


    //setters
    /**
     * Attribuer le paramètre pointsDeVie a la variable pointsDeVie d'un guerrier
     * @param pointsDeVie
     */
    public void setPointsDeVie(int pointsDeVie) {this.pointsDeVie = pointsDeVie;}


    //autres méthodes
    /**
     * Renvoie true si les points de vie du guerrier sont supérieurs à 0, false si les points de vie sont égaux ou inférieurs à 0
     * @return pointsDeVie>0 (<code>true</code> ou <code>false</code>)
     */
    public boolean estVivant(){return pointsDeVie>0;}

    /**
     * Permet à un guerrier d'attaquer le guerrier en paramètre, le guerrier en paramètre subit les dégâts
     * @param autreGuerrier
     */
    public void attaquer(Guerrier autreGuerrier){
        autreGuerrier.subirDegats(GuerrierUtilitaire.de3(force));
    }

    /**
     * Permet à un guerrier de subir des dégâts, set la variable <code>pointsDeVie</code> à 0 si les dégâts subits sont supérieurs aux points de vie
     * @param degats
     */
    protected void subirDegats(int degats){
        if ((pointsDeVie-degats)<=0)
            setPointsDeVie(0);
        else
            setPointsDeVie(pointsDeVie-degats);
    }

}
