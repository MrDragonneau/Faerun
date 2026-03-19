package tp6;

import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

public class TestLogging {

    private static Logger LOGGER = Logger.getLogger(TestLogging.class.getPackageName());

    public static void main(String[] args) {
        LOGGER.log(Level.INFO, "Mon premier log !" );
        Random random = new Random();
        int dividende = random.nextInt(9)+1;
        int diviseur = random.nextInt(3);
        try {
            System.out.println(dividende/diviseur);
            LOGGER.log(Level.INFO, "dividende = " + dividende + ", diviseur = " + diviseur + " et quotient = " + dividende/diviseur);
        }catch (ArithmeticException e){
            LOGGER.log(Level.WARNING, "Attention à une division par zéro peut se produire");
            LOGGER.log(Level.SEVERE, "Le message d'exception : " + e);

        }


    }
}
