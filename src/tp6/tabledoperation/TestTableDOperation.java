package tp6.tabledoperation;

import tp6.TestLogging;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.Logger;

public class TestTableDOperation {
    public static Scanner lec = new Scanner(System.in);

    private static Logger LOGGER = Logger.getLogger(TestLogging.class.getPackageName());
    private static final LogManager logManager = LogManager.getLogManager();

    static{
        try {
            logManager.readConfiguration( new FileInputStream("conf/debug-logging.properties") );
        } catch ( IOException exception ) {
            LOGGER.log( Level.SEVERE, "Cannot read configuration file", exception );
        }
    }


    public static int EntierSansCrash(){
        int reponseUtilisateur = 0;
        try {
            reponseUtilisateur = lec.nextInt(); lec.nextLine();
            return reponseUtilisateur;
        } catch (Exception InputMismatchException) {
            System.out.print("Veuillez rentrer un entier ! ");
            lec.nextLine();
            return EntierSansCrash();
        }
    }

    public static double DoubleSansCrash(){
        double reponseUtilisateur = 0;
        try {
            reponseUtilisateur = lec.nextDouble(); lec.nextLine();
            return reponseUtilisateur;
        } catch (Exception InputMismatchException) {
            System.out.print("Veuillez rentrer un double ! ");
            lec.nextLine();
            return DoubleSansCrash();
        }
    }

    public static OperationEnum transRep(int rep){
        if (rep == 1) {
            LOGGER.log(Level.INFO, "Type d'opération : ADDITION");
            return OperationEnum.ADDITION;
        }
        else if (rep == 2) {
            LOGGER.log(Level.INFO, "Type d'opération : SOUSTRACTION");
            return OperationEnum.SOUSTRACTION;
        }
        else {
            LOGGER.log(Level.INFO, "Type d'opération : MULTIPLICATION");
            return OperationEnum.MULTIPLICATION;
        }
    }

    public static void main(String[] args) {
        int rep = 0;
        System.out.print("Addition (1) ou Soustraction (2) ou Multiplication (3) ? : ");
        do {
            rep = EntierSansCrash();
            if (rep != 1 && rep != 2 && rep != 3)
                System.out.print("Merci de répondre 1 ou 2 ou 3 ! ");
        }while (rep != 1 && rep != 2 && rep != 3);

        TableDOperation tableDOperation = new TableDOperation(transRep(rep));
        for (int i = 0; i < 5; i++) {
            System.out.print(tableDOperation.getOperation(i));
            tableDOperation.getOperation(i).setReponseUtilisateur(DoubleSansCrash());
        }
        System.out.println("Nombre de réponses justes : " + tableDOperation.getNbReponsesJustes());


    }
}
