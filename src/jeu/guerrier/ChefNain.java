package jeu.guerrier;

/**
 * Classe ChefNain héritant de la classe {@link Nain}, un chef nain subit 2 fois moins de dégats qu'un nain classique
 */
public class ChefNain extends Nain{

    //CONSTANTES
    private static final int RESSOURCES = 3;

    //getters
    /**
     * Renvoie la quantité de ressources nécessaire pour entrainer un {@link ChefNain}
     * @return <code>RESSOURCES</code>
     */
    @Override
    public int getRessourcesPourEntrainement(){
        return RESSOURCES;
    }


    //autres méthodes
    /**
     * Réecriture de la fonction subirDegats, un {@link ChefNain} divise par deux les dégats subits
     * @param degats <code>int</code>
     */
    @Override
    public void subirDegats(int degats){
        super.subirDegats(degats/2);
    }
}
