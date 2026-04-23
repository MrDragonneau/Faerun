package jeu.guerrier;

/**
 * Classe Elfe héritant de la classe {@link Guerrier}, un elfe possède 2 fois la force d'un guerrier classique
 */
public class Elfe extends Guerrier{

    //CONSTANTES
    private static final int RESSOURCES = 2;

    //getters
    /**
     * Réecriture de la fonction getForce, un {@link Elfe} multiplie par deux sa force
     */
    @Override
    public int getForce(){
        return super.getForce()*2;
    }

    /**
     * Renvoie la quantité de ressources nécessaire pour entrainer un {@link Elfe}
     * @return <code>RESSOURCES</code>
     */
    @Override
    public int getRessourcesPourEntrainement(){
        return RESSOURCES;
    }
}
