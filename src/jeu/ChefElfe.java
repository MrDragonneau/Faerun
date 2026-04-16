package jeu;

public class ChefElfe extends Guerrier{

    @Override
    public int getForce(){
        return super.getForce()*4;
    }
}
