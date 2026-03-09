package tp2.universite;
public class UniversiteUtilitaire {
    /**
     * Mettre uniquement la première lettre d'une chaine de caractère en majuscule (chaine --> Chaine)
     * @param chaine une chaine de caractère quelconque
     * @return la chaine de caractère originale ave uniquement la première lettre en majuscule
     */
    public static String capitalize(String chaine){
        String first = chaine.substring(0,1).toUpperCase();
        return first + chaine.substring(1).toLowerCase();
    }


    public static void affichePersonne(Personne personne){
        System.out.println("---------------------------------");
        System.out.println("Login : " + personne.getLogin());
        System.out.println("Nom Complet : " + personne.getNomComplet());
        System.out.println("Mail : " + personne.getMail());
        System.out.println("Adresse : " + personne.getAdresse());
    }

    public static void afficheEtudiant(Etudiant etudiant){
        affichePersonne(etudiant);
    }

    public static void affichePersonnel(Personnel personnel){
        affichePersonne(personnel);
        System.out.println("Echelon : " + personnel.getEchelon());
        System.out.println("Point d'indice : " + personnel.getPointDIndice());
        System.out.println("Salaire : " + personnel.getSalaire());
    }
}
