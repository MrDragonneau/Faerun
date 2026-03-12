package tp5.tabledemultiplication;

public class TableDeMultiplication {
    private int nombreTable;

    public TableDeMultiplication(int nombreTable, boolean estMelange){
        this.nombreTable = nombreTable;
    }

    public void initialistation(){}
    public void melange(){}

    public int getNombreReponsesJustes(){return 0;}
    public int getNombreDeMultiplications(){return 0;}
    public Multiplication getMultiplication(int index){return new Multiplication(0,0);}
}
