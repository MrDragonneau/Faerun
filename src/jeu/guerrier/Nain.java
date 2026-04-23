package jeu.guerrier;

/**
 * Classe Nain héritant de la classe {@link Guerrier}, un nain subit 2 fois moins de dégats qu'un guerrier classique
 */
public class Nain extends Guerrier{

    /**
     * Réecriture de la fonction subirDegats, un {@link Nain} divise par deux les dégats subits
     * @param degats <code>int</code>
     */
    @Override
    public void subirDegats(int degats){
        super.subirDegats(degats/2);
    }
}
