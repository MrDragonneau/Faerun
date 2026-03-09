package tp3.etudiant;

import tp2.contrainte.Note;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;

public class TestEtudiantTriMoyenne {

    private static void affichageEtudiants(Collection<Etudiant> etudiants) {
        for(Etudiant etu : etudiants) {
            System.out.println("Moyenne = " + etu.getMoyenne() + " : " + etu.getNom() + ", " + etu.getPrenom());
        }
    }


    public static void main(String[] args) {
        // Créer les étudiants
        Etudiant etudiant1 = new Etudiant("SANZF", "FLORIANT", "Sanz");
        Etudiant etudiant2 = new Etudiant("portepa", "Pierre-Antoine", "Porte");
        Etudiant etudiant3 = new Etudiant("burlatn", "nils", "burlat", "1 rue pas loin", "10 rue des parents");
        Etudiant etudiant4 = new Etudiant("brunetmar", "Raphaël", "Brunet-manquat");
        Etudiant etudiant5 = new Etudiant("brunetmam", "Maxime", "Brunet-manquat");

        // Ajouter des notes aux étudiants
        etudiant1.addNote(new Note(16.0));
        etudiant2.addNote(new Note(9.0));
        etudiant3.addNote(new Note(13.0));
        etudiant4.addNote(new Note(19.0));
        etudiant5.addNote(new Note(18.0));

        // Créer la liste d'étudiants et ajouter les étudiants
        ArrayList<Etudiant> mesEtudiantsTries = new ArrayList<>();
        mesEtudiantsTries.add(etudiant1);
        mesEtudiantsTries.add(etudiant2);
        mesEtudiantsTries.add(etudiant3);
        mesEtudiantsTries.add(etudiant4);
        mesEtudiantsTries.add(etudiant5);


        // Afficher la liste des étudiants avant tri
        System.out.println("----------");
        System.out.println("Les étudiants AVANT Collections.sort() :");
        affichageEtudiants(mesEtudiantsTries);

        // Trier la liste
        Collections.sort(mesEtudiantsTries, Etudiant.CompEtuParMoy);

        // Afficher la liste des étudiants après tri
        System.out.println("----------");
        System.out.println("Les étudiants APRÈS Collections.sort() :");
        affichageEtudiants(mesEtudiantsTries);
    }
}
