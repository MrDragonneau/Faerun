package jeu;

/**
 * Classe Elfe héritant de la classe {@link Guerrier}, un elfe possède 2 fois la force d'un guerrier classique
 */
public class Elfe extends Guerrier{

    /**
     * Réecriture de la fonction getForce, un {@link Elfe} multiplie par deux sa force
     */
    @Override
    public int getForce(){
        return super.getForce()*2;
    }
}
