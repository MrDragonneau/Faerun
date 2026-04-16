package jeu;

public class Nain extends Guerrier{

    @Override
    protected void subirDegats(int degats){
        super.subirDegats(degats/2);
    }
}
