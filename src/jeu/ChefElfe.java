package jeu;

/**
 * Classe ChefElfe héritant de la classe {@link Elfe}, un chef elfe possède 2 fois la force d'un elfe classique
 */
public class ChefElfe extends Elfe{

    /**
     * Réecriture de la fonction getForce, un {@link ChefElfe} multiplie par deux sa force
     */
    @Override
    public int getForce(){
        return super.getForce()*2;
    }
}
