package tp6.tabledoperation;


import java.util.ArrayList;

public class TableDOperation {
    private OperationEnum typeOperation;
    private ArrayList<Operation> opeList = new ArrayList<>();
    private int nbReponsesJustes = 0;
    private final int NOMBREDOPERATIONS = 5;

    public TableDOperation(OperationEnum typeOperation){
        this.typeOperation = typeOperation;
        initialisation();
    }

    private void initialisation() {
        if (typeOperation == OperationEnum.ADDITION) {
            for (int i = 1; i <= getNombreDOperations(); i++)
                opeList.add(new Addition(OperationUtilitaire.arrondir(OperationUtilitaire.randomDouble()), OperationUtilitaire.arrondir(OperationUtilitaire.randomDouble())));
        }
        else if (typeOperation == OperationEnum.SOUSTRACTION) {
            for (int i = 1; i <= getNombreDOperations(); i++)
                opeList.add(new Soustraction(OperationUtilitaire.arrondir(OperationUtilitaire.randomDouble()), OperationUtilitaire.arrondir(OperationUtilitaire.randomDouble())));
        } else if (typeOperation == OperationEnum.MULTIPLICATION) {
            for (int i = 1; i <= getNombreDOperations(); i++)
                opeList.add(new Multiplication(OperationUtilitaire.arrondir(OperationUtilitaire.randomDouble()), OperationUtilitaire.arrondir(OperationUtilitaire.randomDouble())));
        }
    }

    public int getNbReponsesJustes(){
        for (int i = 0; i < 5; i++){
        if (opeList.get(i).isReponseJuste())
            nbReponsesJustes++;
    }
        return nbReponsesJustes;
    }

    public int getNombreDOperations(){return NOMBREDOPERATIONS;}

    public Operation getOperation(int index){
        return opeList.get(index);}
}
