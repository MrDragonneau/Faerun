package tp2.contrainte;

import java.util.Scanner;

public class ContrainteUtilitaire {
    public static ReelContraint saisir(double min, double max){
        Scanner lec = new Scanner(System.in);
        double valeur;

        do {
            System.out.println("saisir reel entre " + min + " et " + max);
            valeur = lec.nextDouble(); lec.nextLine();
        }while (valeur<min || valeur>max);

        ReelContraint reelContraint = new ReelContraint(min, max);
        reelContraint.setValeur(valeur);
        return reelContraint;
    }
}
