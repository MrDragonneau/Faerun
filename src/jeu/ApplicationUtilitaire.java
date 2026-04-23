package jeu;

import java.util.Scanner;

/**
 * Classe Utilitaire pour le bon fonctionnement de l'application
 */
public class ApplicationUtilitaire {
    public static Scanner lec = new Scanner(System.in);

    /**
     * Renvoie 5, 10 ou 15 en fonction du choix de l'utilisateur.
     * Fonction permettant de demander un entier compris dans l'ensemble {5,10,15} à
     * l'utilisateur sans possibilité de crash. La fonction redemande à l'utilisateur de
     * rentrer une nouvelle valeur tant qu'il ne rentre pas 5, 10 ou 15.
     * @return <code>int</code> (5, 10 ou 15)
     */
    public static int EntierSansCrash(){
        int reponseUtilisateur = 0; //initialisation de la variable reponseUtilisateur

        try {//on prend en compte l'exception causé par une entrée utilisateur non conforme (autre chose qu'un entier)
            while (reponseUtilisateur != 5 && reponseUtilisateur != 10 && reponseUtilisateur != 15) {
                //tant que la reponse n'est ni égale à 5 ni égale à 10 ni égale à 15 on redemande une nouvelle réponse à l'utilisateur.
                reponseUtilisateur = lec.nextInt();
                lec.nextLine();
                if (reponseUtilisateur != 5 && reponseUtilisateur != 10 && reponseUtilisateur != 15){
                    System.out.print("Veuillez rentrer soit 5 soit 10 soit 15 ");;//on demande à l'utilisateur de rentrer une valeur valide

                }
            }
            return reponseUtilisateur;//on renvoie la réponse de l'utilisateur
        } catch (Exception InputMismatchException) {//on traite le cas ou l'utilisateur aurait rentré autre chose qu'un entier
            System.out.print("Veuillez rentrer soit 5 soit 10 soit 15 ");//on demande à l'utilisateur de rentrer une valeur valide
            lec.nextLine();
            return EntierSansCrash();//rappel de la fonction pour avoir un résultat dans tous les cas
        }
    }

}
