package tp6.tabledoperation;


import tp6.TestLogging;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.Logger;

public class TableDOperation {
    private OperationEnum typeOperation;
    private ArrayList<Operation> opeList = new ArrayList<>();
    private int nbReponsesJustes = 0;
    private final int NOMBREDOPERATIONS = 5;

    private static Logger LOGGER = Logger.getLogger(TestLogging.class.getPackageName());
    private static final LogManager logManager = LogManager.getLogManager();

    static{
        try {
            logManager.readConfiguration( new FileInputStream("conf/debug-logging.properties") );
        } catch ( IOException exception ) {
            LOGGER.log( Level.SEVERE, "Cannot read configuration file", exception );
        }
    }

    public TableDOperation(OperationEnum typeOperation){
        this.typeOperation = typeOperation;
        initialisation();
    }

    private void initialisation() {
        LOGGER.log(Level.INFO, "Initialisation des opérations");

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
        if (opeList.get(i).isReponseJuste()) {
            LOGGER.log(Level.INFO, "Une réponse juste de l'utilisateur");
            nbReponsesJustes++;
        } else if (!opeList.get(i).isReponseJuste()) {
            LOGGER.log(Level.WARNING, "Une réponse fausse de l'utilisateur");
        }
        }
        return nbReponsesJustes;
    }

    public int getNombreDOperations(){return NOMBREDOPERATIONS;}

    public Operation getOperation(int index){
        return opeList.get(index);}
}
