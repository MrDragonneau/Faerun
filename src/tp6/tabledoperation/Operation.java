package tp6.tabledoperation;

import tp5.tabledemultiplication.ErreurMultiplicationException;
import tp6.TestLogging;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.Logger;

public abstract class Operation {
    private double t1;
    private double t2;
    private Double reponseUtilisateur;

    private static Logger LOGGER = Logger.getLogger(TestLogging.class.getPackageName());
    private static final LogManager logManager = LogManager.getLogManager();

    static{
        try {
            logManager.readConfiguration( new FileInputStream("conf/debug-logging.properties") );
        } catch ( IOException exception ) {
            LOGGER.log( Level.SEVERE, "Cannot read configuration file", exception );
        }
    }

    public Operation(double t1, double t2){
        this.t1 = t1;
        this.t2 = t2;
        reponseUtilisateur = null;
        LOGGER.log(Level.INFO, "Création d'opération avec les termes " + t1 + " et " + t2);

    }

    public void setReponseUtilisateur(double reponseUtilisateur, boolean modeSansErreur) throws ErreurOperationException{
        if (!(reponseUtilisateur==OperationUtilitaire.arrondir(calculResultat())) && modeSansErreur) {
            LOGGER.log(Level.WARNING, "Une réponse fausse de l'utilisateur");
            throw new ErreurOperationException("Réponse fausse");
        }
        LOGGER.log(Level.INFO, "Une réponse juste de l'utilisateur");
        this.reponseUtilisateur = reponseUtilisateur;}

    public boolean existeReponseUtilisateur(){return reponseUtilisateur != null;}
    public boolean isReponseJuste(){
        if (existeReponseUtilisateur())
            return reponseUtilisateur == OperationUtilitaire.arrondir(calculResultat());
        else
            return false;
    }
    public abstract double calculResultat();

    public double getT1() {return t1;}
    public double getT2() {return t2;}
}
