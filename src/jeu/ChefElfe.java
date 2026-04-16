package jeu;

public class ChefElfe extends Elfe{

    @Override
    public int getForce(){
        return super.getForce()*2;
    }
}
