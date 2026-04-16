package jeu;

public class ChefNain extends Nain{

    @Override
    protected void subirDegats(int degats){
        super.subirDegats(degats/2);
    }
}
