package jeu.guerrier;

/**
 * Classe ChefElfe héritant de la classe {@link Elfe}, un chef elfe possède 2 fois la force d'un elfe classique
 */
public class ChefElfe extends Elfe{

    //CONSTANTES
    private static final int RESSOURCES = 4;

    //getters
    /**
     * Réecriture de la fonction getForce, un {@link ChefElfe} multiplie par deux sa force
     */
    @Override
    public int getForce(){
        return super.getForce()*2;
    }

    /**
     * Renvoie la quantité de ressources nécessaire pour entrainer un {@link ChefElfe}
     * @return <code>RESSOURCES</code>
     */
    @Override
    public int getRessourcesPourEntrainement(){
        return RESSOURCES;
    }
}
