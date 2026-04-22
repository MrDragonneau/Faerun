package jeu;

import java.util.Scanner;

public class ApplicationUtilitaire {
    public static Scanner lec = new Scanner(System.in);

    public static int EntierSansCrash(){
        int reponseUtilisateur = 0;
        try {
            while (reponseUtilisateur != 5 && reponseUtilisateur != 10 && reponseUtilisateur != 15) {
                reponseUtilisateur = lec.nextInt();
                lec.nextLine();
                if (reponseUtilisateur != 5 && reponseUtilisateur != 10 && reponseUtilisateur != 15){
                    System.out.print("Veuillez rentrer soit 5 soit 10 soit 15 ");

                }
            }
            return reponseUtilisateur;
        } catch (Exception InputMismatchException) {
            System.out.print("Veuillez rentrer soit 5 soit 10 soit 15 ");
            lec.nextLine();
            return EntierSansCrash();
        }
    }

}
