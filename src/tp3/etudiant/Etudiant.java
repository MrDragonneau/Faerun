package tp3.etudiant;
import tp2.contrainte.Note;
import tp2.universite.Personne;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Comparator;


public class Etudiant extends Personne implements Comparable<Etudiant> {
    //attributs
    private String adresseParents;
    private ArrayList<Note> notes;
    private Groupe groupe;
    public static final Comparator<Etudiant> CompEtuParMoy = new Comparator<Etudiant>() {
        @Override
        public int compare(Etudiant etudiant, Etudiant t1) {
            if (etudiant.getMoyenne()<t1.getMoyenne())
                return -1;
            else if (etudiant.getMoyenne()>t1.getMoyenne())
                return 1;
            else
                return 0;


        }
    };

    //constructeurs
    public Etudiant(String login, String nom, String prenom){
        super(login, nom, prenom);
        notes = new ArrayList<>();
    }

    public Etudiant(String login, String nom, String prenom, String adresseParents){
        super(login, nom, prenom);
        this.adresseParents = adresseParents;
        notes = new ArrayList<>();
    }

    public Etudiant(String login, String nom, String prenom, String adresseEtudiant, String adresseParents) {
        super(login, nom, prenom, adresseEtudiant);
        this.adresseParents = adresseParents;
        notes = new ArrayList<>();
    }

    //getters
    @Override
    public String getMail(){return super.getPrenom().toLowerCase() + "." + super.getNom().toLowerCase() + "@etu.univ-grenoble-alpes.fr";}

    @Override
    public String getAdresse(){
        if (super.existAdresse() && !existAdresseParent())
            return super.getAdresse();

        else if(super.existAdresse() && existAdresseParent())
            return super.getAdresse() + " (adresse parents : " + getAdresseParents() + ")";

        else if (!super.existAdresse() && existAdresseParent())
            return "adresse parents : " + getAdresseParents();

        else
            return "aucune";
    }

    public double getMoyenne(){
        if (notes.isEmpty())
            return -1;
        double sum = 0;
        for (int i = 0; i<notes.size(); i++)
            sum += notes.get(i).getValeur();
        return sum/notes.size();}

    public String getNotes(){
        String strNotes = "";
        for (int i = 0; i < notes.size(); i++)
            strNotes = strNotes + " " + notes.get(i);
        return strNotes;}

    //setters
    public void setAdresse(String adresse, String adresseParents) {
        setAdresse(adresse);
        this.adresseParents = adresseParents;}


    public boolean existAdresseParent(){
        return adresseParents != null && !adresseParents.isEmpty();
    }

    public String getAdresseParents(){
        return adresseParents;
    }

    public void addNote(Note note){
        notes.add(note);
    }

    public boolean existGroupe(){
        return groupe != null;
    }

    public boolean isContainedGroupe(Groupe groupe){
        if (this.groupe.getLibelle().compareTo(groupe.getLibelle()) == 0)
            return true;
        else
            return false;
    }

    public Groupe getGroupe(){return groupe;}

    public void setGroupe(Groupe groupe){
        if (groupe != null && groupe != getGroupe()) {
            if (this.getGroupe() != null) {
                this.groupe.removeEtudiant(this);
                this.groupe = groupe;
                this.groupe.addEtudiant(this);
            } else {
                this.groupe = groupe;
                this.groupe.addEtudiant(this);
            }
        }
    }

    @Override
    public int compareTo(Etudiant etudiant){
//        if ((this.getNom().compareTo(etudiant.getNom()) < 0) ||
//                (this.getNom().compareTo(etudiant.getNom()) == 0) && (this.getPrenom().compareTo(etudiant.getPrenom()) < 0))
//            return -1;
//        else if ((this.getNom().compareTo(etudiant.getNom()) == 0) && (this.getPrenom().compareTo(etudiant.getPrenom()) == 0))
//            return 0;
//        else
//            return 1;

        // NOM ?
        if (this.getNom().compareTo(etudiant.getNom()) == 0) {

            // PRENOM ?
            return this.getPrenom().compareTo(etudiant.getPrenom());

        } else {
            return this.getNom().compareTo(etudiant.getNom());
        }

    }


    @Override
    public boolean existAdresse(){
        return super.existAdresse() || existAdresseParent();
    }

}




