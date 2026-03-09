package tp1;

import java.util.Scanner;

public class TestString {
    public static void main(String[] args) {
        Scanner entree = new Scanner(System.in); //déclaration d'une variable entree de type scanner
        System.out.print("Donner une chaîne de caractères (maChaine) : ");
        String maChaine = entree.nextLine(); //déclaration d'un variable maChaine de type String et
        // initialisation de cette même variable avec une entree utilisateur

        System.out.println(maChaine);//affichage de la variable maChaine (System.out.println())

        System.out.println("1. Nombre de caractères de la chaîne de caractères maChaine : " + maChaine.length());//affichage de la longueure de la chaine maChaine (.lenght())
        System.out.println("2. La chaîne de caractères maChaine en majuscule : " + maChaine.toUpperCase());//affichage de la chaine maChaine en majuscule (.toUpperCase())

        System.out.print("3. Donner une deuxieme chaîne de caractères (deuxiemeChaine) : ");
        String maDeuxiemeChaine = entree.nextLine();//déclaration d'un variable maDeuxiemeChaine de type String et
        // initialisation de cette même variable avec une entree utilisateur


        if (maChaine.equals(maDeuxiemeChaine))//contrôler que les deux chaînes sont identiques
            System.out.println("=> Les deux chaînes sont identiques - sans tenir compte de la casse.");//si elle le sont afficher "identique"
        else
            System.out.println("=> Les deux chaînes ne sont pas identiques - sans tenir compte de la casse.");//sinon afficher "pas identique"


        if (maChaine.equals(maChaine.toLowerCase()))//contrôler que les deux chaînes sont identiques,
            // donc que maChaine est bien égale à maChaine passée en minuscule et donc qu'elle est bien en minuscule à l'origine
            System.out.println("4. La chaîne de caractères maChaine est en minuscule.");
        else
            System.out.println("4. La chaîne de caractères maChaine n'est pas en minuscule.");

        System.out.println("5. La chaîne de caractères maChaine en majuscule sans les 'blancs' en début et fin de chaîne : " + maChaine.toUpperCase().trim());//affiche maChaine sans espace au début et à la fin (.trim())
        // et tout en majuscule (.toUpperCase())

        StringBuilder palindrome = new StringBuilder(maChaine);
        if (palindrome.reverse().toString().equals(maChaine))
            System.out.println("6. La chaîne de caractères maChaine est un palindrome.");
        else
            System.out.println("6. La chaîne de caractères maChaine n'est pas un palindrome.");

    }
}
