package jeu;

public class Elfe extends Guerrier{

    @Override
    public int getForce(){
        return super.getForce()*2;
    }
}
