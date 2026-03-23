package tp6.tabledoperation;

public abstract class Operation {
    private double t1;
    private double t2;
    private Double reponseUtilisateur;

    public Operation(double t1, double t2){
        this.t1 = t1;
        this.t2 = t2;
        reponseUtilisateur = null;
    }

    public void setReponseUtilisateur(double reponseUtilisateur) {this.reponseUtilisateur = reponseUtilisateur;}
    public boolean existeReponseUtilisateur(){return reponseUtilisateur != null;}
    public boolean isReponseJuste(){
        if (existeReponseUtilisateur())
            return reponseUtilisateur == calculResultat();
        else
            return false;
    }
    public abstract double calculResultat();

    public double getT1() {return t1;}
    public double getT2() {return t2;}
}
