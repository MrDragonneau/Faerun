package tp6.tabledoperation;

import java.util.Scanner;

public class TestTableDOperation {
    public static Scanner lec = new Scanner(System.in);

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

    public static OperationEnum transRep(int rep){
        if (rep == 1)
            return OperationEnum.ADDITION;
        else if (rep == 2)
            return OperationEnum.SOUSTRACTION;
        else
            return OperationEnum.MULTIPLICATION;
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
            tableDOperation.getOperation(i).setReponseUtilisateur(lec.nextDouble());
            lec.nextLine();
        }
        System.out.println("Nombre de réponses justes : " + tableDOperation.getNbReponsesJustes());


    }
}
