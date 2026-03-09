package tp2.contrainte;

public class Note extends ReelContraint{
    //constructeurs
    public Note(){
        super(0,20);
    }

    public Note(double valeur){
        super(0,20);
        if (valeur<0)
            super.setValeur(0);
        else if (valeur>20)
            super.setValeur(20);
        else
        super.setValeur(valeur);
    }
}
