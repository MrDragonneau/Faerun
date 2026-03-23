package tp6.tabledoperation;

public class Multiplication extends Operation{


    public Multiplication(double t1, double t2){
        super(t1, t2);
    }

    @Override
    public double calculResultat(){
        return super.getT1() * super.getT2();
    }

    @Override
    public String toString(){
        return super.getT1() + " * " + super.getT2() + " = ";
    }
}
