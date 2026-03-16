package tp5.tabledemultiplication;

import java.util.ArrayList;
import java.util.Collections;

public class TableDeMultiplication {
    private int nombreTable;
    private boolean estMelange;
    private int nbReponsesJustes;
    private ArrayList<Multiplication> multList = new ArrayList<>();

    public TableDeMultiplication(int nombreTable, boolean estMelange){
        this.nombreTable = nombreTable;
        this.estMelange = estMelange;
    }

    public void initialistation(){
         for (int i = 1; i <= 10; i++)
             multList.add(new Multiplication(getNombreDeMultiplications(), i));
         if (estMelange)
             melange();
    }
    public void melange(){Collections.shuffle(multList);}

    public int getNombreReponsesJustes(){
        for (int i = 0; i < 10; i++){
            if (multList.get(i).isReponseJuste())
                nbReponsesJustes ++;
        }
        return nbReponsesJustes;}

    public int getNombreDeMultiplications(){return nombreTable;}

    public Multiplication getMultiplication(int index){return multList.get(index);}
}
