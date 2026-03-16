package tp5.tabledemultiplication;

import java.util.Scanner;

public class TestTableDeMultiplication {
    public static void main(String[] args) {
        Scanner lec = new Scanner(System.in);
        boolean estMelangee = false;


        System.out.print("Donner un nombre pour la table de multiplication entre 1 et 10 : ");
        int nombreTable = lec.nextInt(); lec.nextLine();
        while (nombreTable < 1 || nombreTable > 10) {
            System.out.print("Merci de répondre entre 1 et 10 ? ");
            nombreTable = lec.nextInt();
            lec.nextLine();
        }

        System.out.print("Entrainement 1 ou exercice 2 ? ");
        int entrainementOuExercice = lec.nextInt(); lec.nextLine();
        while (entrainementOuExercice != 1 && entrainementOuExercice != 2 ) {
            System.out.print("Merci de répondre par 1 ou 2 ? ");
            entrainementOuExercice = lec.nextInt();
            lec.nextLine();
        }

        if (entrainementOuExercice == 2)
            estMelangee = true;

        TableDeMultiplication tableDeMultiplication = new TableDeMultiplication(nombreTable, estMelangee);
        tableDeMultiplication.initialistation();

        System.out.println("Donner les réponses aux multiplications : ");

        for (int i = 0; i < 10; i++){
            System.out.print(tableDeMultiplication.getMultiplication(i));
            tableDeMultiplication.getMultiplication(i).setReponseUtilisateur(lec.nextInt());
        }

        System.out.println("Nombre de réponses justes : " + tableDeMultiplication.getNombreReponsesJustes());

    }
}
