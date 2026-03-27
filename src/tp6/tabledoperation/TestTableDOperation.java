package tp6.tabledoperation;

import tp5.tabledemultiplication.ErreurMultiplicationException;
import tp5.tabledemultiplication.Multiplication;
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


    public static boolean ModeSansErreur(){
        Boolean modeSansErreur = null;
        try {
            modeSansErreur = lec.nextBoolean(); lec.nextLine();
            return modeSansErreur;
        } catch (Exception InputMismatchException) {
            System.out.print("Merci de répondre par true ou false ? ");
            lec.nextLine();
            return ModeSansErreur();
        }
    }

    public static double ReponseUtilisateur(Operation operation){
        double reponseUtilisateur = 0;
        try {
            reponseUtilisateur = lec.nextDouble(); lec.nextLine();
            return reponseUtilisateur;
        } catch (Exception InputMismatchException) {
            System.out.println("Votre réponse n'est pas correcte, réessayer !");
            System.out.print(operation);
            lec.nextLine();
            return ReponseUtilisateur(operation);
        }
    }


    private static void demandeReponseUtilisateur(Operation operation){

        System.out.print(operation);

        double reponseUtilisateur = ReponseUtilisateur(operation);

        try {
            operation.setReponseUtilisateur(reponseUtilisateur, true);
        }catch (ErreurOperationException e){
            System.out.println("Votre réponse n'est pas correcte, réessayer !");
            demandeReponseUtilisateur(operation);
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

        System.out.print("Mode sans erreur true ou false ? ");
        boolean modeSansErreur = ModeSansErreur();
        LOGGER.log(Level.INFO, "Mode sans erreur : " + modeSansErreur);


        TableDOperation tableDOperation = new TableDOperation(transRep(rep));

        if (modeSansErreur){
            for (int i = 0; i < 5; i++)
                demandeReponseUtilisateur(tableDOperation.getOperation(i));
        }else{
            for (int i = 0; i < 5; i++) {
                try {
                    System.out.print(tableDOperation.getOperation(i));
                    tableDOperation.getOperation(i).setReponseUtilisateur(DoubleSansCrash(), false);
                    System.out.println("Nombre de réponses justes : " + tableDOperation.getNbReponsesJustes());
                } catch (ErreurOperationException e) {}
            }
        }


    }
}
