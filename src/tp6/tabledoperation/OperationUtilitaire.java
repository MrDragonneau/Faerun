package tp6.tabledoperation;

import tp6.TestLogging;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.Logger;

public class OperationUtilitaire {
    private static final Random random = new Random();
    private static final int RANGE_MAX = 200;
    private static final int ARRONDI = 10;

    // Retourne une valeur de type double entre 0 et RANGE_MAX/ARRONDI
    public static double randomDouble() {
        return (double) random.nextInt(RANGE_MAX) / ARRONDI;
    }

    // Retourne la valeur double arrondi
    // Evite les erreurs de calcul du au double en Java
    public static double arrondir(double valeur) {
        return (double) Math.round(valeur * ARRONDI) / ARRONDI;
    }

}
