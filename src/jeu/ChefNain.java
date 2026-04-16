package jeu;

/**
 * Classe ChefNain héritant de la classe {@link Nain}, un chef nain subit 2 fois moins de dégats qu'un nain classique
 */
public class ChefNain extends Nain{

    /**
     * Réecriture de la fonction subirDegats, un {@link ChefNain} divise par deux les dégats subits
     * @param degats
     */
    @Override
    protected void subirDegats(int degats){
        super.subirDegats(degats/2);
    }
}
