package tp1.universite;

public class TestEtudiant {
    public static void main(String[] args) {
        // Création des étudiants
        // (IMPORTANT mettre des valeurs qui ne respectent pas les contraintes
        //    pour vérifier leur prise en compte)
        Etudiant etudiant1 = new Etudiant("DUPONTP", "pierre", "DUPONT");
        Etudiant etudiant2 = new Etudiant("martinf", "francis", "martin");

        // Définition d'une adresse pour l'etudiant2
        etudiant1.setAdresse("2 Place Doyen Gosse");
        etudiant1.addNote(15);
        etudiant1.addNote(10);
        etudiant1.addNote(5);
        etudiant1.setGroupe(new Groupe("A"));
        EtudiantUtilitaire.affiche(etudiant1);
        EtudiantUtilitaire.affiche(etudiant2);

    }
}
