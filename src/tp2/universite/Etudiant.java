package tp2.universite;
import java.util.ArrayList;
import tp2.contrainte.Note;

public class Etudiant extends Personne {
    //attributs
    private String adresseParents;
    private Note[] notes;
    private int nbNotes;

    //constructeurs
    public Etudiant(String login, String nom, String prenom){
        super(login, nom, prenom);
        notes = new Note[5];
    }

    public Etudiant(String login, String nom, String prenom, String adresseParents){
        super(login, nom, prenom);
        this.adresseParents = adresseParents;
        notes = new Note[5];
    }

    public Etudiant(String login, String nom, String prenom, String adresseEtudiant, String adresseParents) {
        super(login, nom, prenom, adresseEtudiant);
        this.adresseParents = adresseParents;
        notes = new Note[5];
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
        if (nbNotes == 0)
            return -1;
        double sum = 0;
        for (int i = 0; i<nbNotes; i++)
            sum += notes[i].getValeur();
        return sum/nbNotes;}

    public String getNotes(){
        String strNotes = "";
        for (int i = 0; i < nbNotes; i++)
            strNotes = strNotes + " " + notes[i];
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

    public void addNote(double note){
        if (nbNotes < 5) {
            notes[nbNotes].setValeur(note);
            nbNotes++;
            System.out.println(nbNotes);
        }
    }

    @Override
    public boolean existAdresse(){
        return super.existAdresse() || existAdresseParent();
    }

}
