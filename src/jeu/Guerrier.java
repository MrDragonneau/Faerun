package jeu;

/**
 * Classe guerrier permettant des combats entre 2 guerriers avec gestion des points de vie de la force.
 */

public abstract class Guerrier {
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
     * Renvoie la force d'un {@link Guerrier}
     * @return <code>force</code>
     */
    public int getForce() {
        return force;
    }

    /**
     * Renvoie les points de vie d'un {@link Guerrier}
     * @return <code>pointsDeVie</code>
     */
    public int getPointsDeVie() {
        return pointsDeVie;
    }


    //setters
    /**
     * Attribuer le paramètre pointsDeVie a la variable pointsDeVie d'un {@link Guerrier}
     * @param pointsDeVie
     */
    public void setPointsDeVie(int pointsDeVie) {
        this.pointsDeVie = pointsDeVie;
    }


    //autres méthodes
    /**
     * Renvoie true si les points de vie du {@link Guerrier} sont supérieurs à 0, false si les points de vie sont égaux ou inférieurs à 0
     * @return pointsDeVie>0 (<code>true</code> ou <code>false</code>)
     */
    public boolean estVivant(){
        return getPointsDeVie()>0;
    }

    /**
     * Permet à un {@link Guerrier} d'attaquer le {@link Guerrier} en paramètre, le {@link Guerrier} en paramètre subit les dégâts
     * @param autreGuerrier
     */
    public void attaquer(Guerrier autreGuerrier){
        //appel de la fonction subirDegats sur le Guerrier passé en paramètre avec un de3 de force
        // (on lance x fois un dé à trois faces, x étant la valeur de la force du guerrier)
        autreGuerrier.subirDegats(GuerrierUtilitaire.de3(getForce()));
    }

    /**
     * Permet à un {@link Guerrier} de subir des dégâts, set la variable <code>pointsDeVie</code> à 0 si les dégâts subits sont supérieurs aux points de vie
     * @param degats
     */
    protected void subirDegats(int degats){
        //Si les dégats sont supérieurs aux points de vie alors les points de vie sont mis à 0 (pour éviter les valeurs négatives)
        //Sinon on soustrait les dégats aux points de vie
        if ((getPointsDeVie()-degats)<=0)
            setPointsDeVie(0);
        else
            setPointsDeVie(getPointsDeVie()-degats);
    }

}
