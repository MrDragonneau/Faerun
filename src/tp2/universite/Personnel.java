package tp2.universite;

public class Personnel extends Personne{
    //attributs
    private int echelon;
    private double pointDIndice;
    public static final int MIN_ECHELLON = 1;
    public static final int MAX_ECHELLON = 4;
    public static final float MIN_POINTDINDICE = 1000;
    public static final float MAX_POINTDINDICE = 1200;




    //constructeurs
    Personnel(String login, String prenom, String nom){
        super(login, nom, prenom);
        echelon = MIN_ECHELLON;
        pointDIndice = MIN_POINTDINDICE;
    }
    Personnel(String login, String prenom, String nom, int echelon, double ptIndice){
        super(login, nom, prenom);
        setEchelon(echelon);
        setPointDIndice(ptIndice);
    }


    //getters
    public int getEchelon() {return echelon;}
    public double getPointDIndice() {return pointDIndice;}
    public double getSalaire() {return echelon*pointDIndice;}
    public String getMail(){return super.getPrenom().toLowerCase() + "." + super.getNom().toLowerCase() + "@univ-grenoble-alpes.fr";}

    //setters
    public void setEchelon(int echelon){
        if (echelon < MIN_ECHELLON)
            this.echelon = MIN_ECHELLON;
        else if (echelon > MAX_ECHELLON)
            this.echelon = MAX_ECHELLON;
        else
        this.echelon = echelon;
    }
    public void setPointDIndice(double pointDIndice) {
        if (pointDIndice < MIN_POINTDINDICE)
            this.pointDIndice = MIN_POINTDINDICE;
        else if (pointDIndice > MAX_POINTDINDICE)
            this.pointDIndice = MAX_POINTDINDICE;
        else
            this.pointDIndice = pointDIndice;}
}
