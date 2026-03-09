package tp1.universite;

public class EtudiantUtilitaire {
    /**
     * Mettre uniquement la première lettre d'une chaine de caractère en majuscule (chaine --> Chaine)
     * @param chaine une chaine de caractère quelconque
     * @return la chaine de caractère originale ave uniquement la première lettre en majuscule
     */
    public static String capitalize(String chaine){
        String first = chaine.substring(0,1).toUpperCase();
        return first + chaine.substring(1).toLowerCase();
    }

    public static void affiche(Etudiant etudiant){
        System.out.println("---------------------------------");
        System.out.println("Login : " + etudiant.getLogin());
        System.out.println("Nom Complet : " + etudiant.getNomComplet());
        System.out.println("Groupe : " + etudiant.getGroupe().getLibelle());
        System.out.println("Mail : " + etudiant.getMail());
        System.out.println("Adresse : " + etudiant.getAdresse());
        if (etudiant.getMoyenne() > -1) {
            System.out.println("Moyenne : " + etudiant.getMoyenne());
            System.out.println(etudiant.getNbNotes() + " notes : " + etudiant.getNotes());
        }else
            System.out.println("Moyenne : aucune note");

    }
}
