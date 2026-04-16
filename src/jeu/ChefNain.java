package jeu;

public class ChefNain extends Guerrier{

    @Override
    protected void subirDegats(int degats){
        super.subirDegats(degats/4);
    }
}
