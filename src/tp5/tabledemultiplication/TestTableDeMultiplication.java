package tp5.tabledemultiplication;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TestTableDeMultiplication {
    public static Scanner lec = new Scanner(System.in);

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

    public static int ReponseUtilisateur(Multiplication multiplication){
        int reponseUtilisateur = 0;
        try {
            reponseUtilisateur = lec.nextInt(); lec.nextLine();
            return reponseUtilisateur;
        } catch (Exception InputMismatchException) {
            System.out.println("Votre réponse n'est pas correcte, réessayer !");
            System.out.print(multiplication);
            lec.nextLine();
            return ReponseUtilisateur(multiplication);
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

    private static void demandeReponseUtilisateur(Multiplication multiplication){

        System.out.print(multiplication);

        int reponseUtilisateur = ReponseUtilisateur(multiplication);

        try {
            multiplication.setReponseUtilisateur(reponseUtilisateur, true);
        }catch (ErreurMultiplicationException e){
            System.out.println("Votre réponse n'est pas correcte, réessayer !");
            demandeReponseUtilisateur(multiplication);
        }
    }

    public static void main(String[] args){
        boolean estMelangee = false;


        System.out.print("Donner un nombre pour la table de multiplication entre 1 et 10 : ");
        int nombreTable = EntierSansCrash();
        while (nombreTable < 1 || nombreTable > 10) {
            System.out.print("Merci de répondre entre 1 et 10 ! ");
            nombreTable = EntierSansCrash();
        }

        System.out.print("Entrainement 1 ou exercice 2 ? ");
        int entrainementOuExercice = EntierSansCrash();
        while (entrainementOuExercice != 1 && entrainementOuExercice != 2 ) {
            System.out.print("Merci de répondre par 1 ou 2 ! ");
            entrainementOuExercice = EntierSansCrash();
        }
        if (entrainementOuExercice == 2)
            estMelangee = true;


        System.out.print("Mode sans erreur true ou false ? ");
        boolean modeSansErreur = ModeSansErreur();


        TableDeMultiplication tableDeMultiplication = new TableDeMultiplication(nombreTable, estMelangee);
        tableDeMultiplication.initialistation();

        System.out.println("Donner les réponses aux multiplications : ");

        if (modeSansErreur){
            for (int i = 0; i < 10; i++){
                demandeReponseUtilisateur(tableDeMultiplication.getMultiplication(i));
            }
        }else {
            for (int i = 0; i < 10; i++){
                try {
                    System.out.print(tableDeMultiplication.getMultiplication(i));
                    tableDeMultiplication.getMultiplication(i).setReponseUtilisateur(lec.nextInt(), false);
                    lec.nextLine();
                    System.out.println("Nombre de réponses justes : " + tableDeMultiplication.getNombreReponsesJustes());
                }catch (ErreurMultiplicationException e){}
            }
        }



    }
}
