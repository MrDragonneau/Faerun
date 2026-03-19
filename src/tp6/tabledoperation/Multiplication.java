package tp6.tabledoperation;

public class Multiplication {
    private double t1;
    private double t2;

    public Multiplication(double t1, double t2){
        this.t1 = t1;
        this.t2 = t2;
    }

    public double calculResultat(){
        return t1 * t2;
    }

    @Override
    public String toString(){
        return t1 + "*" + t2;
    }
}
