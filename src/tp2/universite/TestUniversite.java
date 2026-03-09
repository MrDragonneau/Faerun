package tp2.universite;

import java.util.ArrayList;

public class TestUniversite {
    public static void main(String[] args) {

        // Création de trois étudiants
        Etudiant etudiant1 = new Etudiant("SANZF", "FLORIANT", "Sanz");
        Etudiant etudiant2 = new Etudiant("portepa", "Pierre-Antoine", "Porte");
        Etudiant etudiant3 = new Etudiant("burlatn", "nils", "burlat", "1 rue pas loin", "10 rue des parents");

        // Ajouter l'adresse de ses parents à l'étudiant1
        // Ajouter l'adresse personnelle de l'étudiant2
        etudiant1.setAdresse("13 rue à côté", "23 rue beaucoup plus loin");
        etudiant2.setAdresse("30 avenue Berlioz");

        ArrayList<Etudiant> etudiants = new ArrayList<>();
        etudiants.add(etudiant1);
        etudiants.add(etudiant2);
        etudiants.add(etudiant3);

        // Affichage des étudiants
        for (Etudiant etudiant : etudiants) {
            UniversiteUtilitaire.afficheEtudiant(etudiant);
        }


        // Création de 3 personnels
        Personnel personnel1 = new Personnel("hilin", "Nicolas", "HILI");
        Personnel personnel2 = new Personnel("brunetf", "Francis", "Brunet-Manquat", 0, 1400);
        Personnel personnel3 = new Personnel("lejeuna", "Anne", "Lejeune");
        personnel3.setEchelon(5);
        personnel3.setPointDIndice(900);

        // Créer et ajouter les personnels à une liste de personnels
        ArrayList<Personnel> personnels = new ArrayList<>();
        personnels.add(personnel1);
        personnels.add(personnel2);
        personnels.add(personnel3);

        // Affichage du personnel
        for (Personnel personnel : personnels) {
            UniversiteUtilitaire.affichePersonnel(personnel);
        }
    }
}
