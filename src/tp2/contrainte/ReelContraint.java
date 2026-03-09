package tp2.contrainte;

public class ReelContraint{
    //attributs
    private double min;
    private double max;
    private double valeur;

    //constructeurs
    ReelContraint(double min, double max){
        this.min = min;
        this.max = max;
        valeur = min;
    }

    //getters
    public double getValeur() {return valeur;}

    //setters
    public void setValeur(double valeur) {
        if (valeur>=min && valeur<= max)
            this.valeur = valeur;}

    //autres méthodes
    @Override
    public String toString(){
        return "valeur: " + valeur + ", min: " + min + ", max: " + max;
    }
}
