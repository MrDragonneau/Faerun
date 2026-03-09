package tp1.universite;

public class Etudiant {

    // attributs
    private String login;
    private String nom;
    private String prenom;
    private String adresse;
    private double[] notes;
    private int nbNotes;
    private Groupe groupe;

    // constructeur
    public Etudiant(String login, String nom, String prenom){
        setLogin(login);
        setNom(nom);
        setPrenom(prenom);
        notes = new double[5];
    }

    // getters
    public String getLogin(){return login;}
    public String getNom(){return nom;}
    public String getPrenom(){return prenom;}
    public String getNomComplet(){return prenom + " " + nom;}
    public String getMail(){return prenom.toLowerCase() + "." + nom.toLowerCase() + "@etu.univ-grenoble-alpes.fr";}
    public int getNbNotes(){return nbNotes;}

    /**
     *
     * @return l'adresse d'un étudiant s'il en a une sinon "aucune"
     */
    public String getAdresse(){
        if(existAdresse())
            return adresse;
        else
            return "aucune";
    }
    /**
     *
     * @return la Moyenne d'un étudiant, -1 si l'étudiant n'a pas de notes
     */
    public double getMoyenne(){
        if (nbNotes == 0)
            return -1;
        double sum = 0;
        for (int i = 0; i<nbNotes; i++)
            sum += notes[i];
        return sum/nbNotes;}

    /**
     *
     * @return une chaine de caractère composée des notes de l'étudiant séparées par des espaces
     */
    public String getNotes(){
        String strNotes = "";
        for (int i = 0; i < nbNotes; i++)
            strNotes = strNotes + " " + notes[i];
        return strNotes;}

    /**
     *
     * @return le groupe de l'étudiant s'il appartient à un groupe, aucun sinon
     */
    public Groupe getGroupe(){
        if (existGroupe())
            return groupe;
        else
            return new Groupe("aucun");
    }

    //setters
    public void setLogin(String login){this.login = login.toLowerCase();}
    public void setNom(String nom) {this.nom = EtudiantUtilitaire.capitalize(nom);}
    public void setPrenom(String prenom) {this.prenom = EtudiantUtilitaire.capitalize(prenom);}
    public void setAdresse(String adresse) {this.adresse = adresse;}
    public void setGroupe(Groupe groupe){this.groupe = groupe;}


    //autres méthodes
    /**
     * Vérifier l'existence d'une adresse pour l'étudiant
     * @return <code>true</code> si l'étudiant à une adresse, <code>false</code> sinon
     */
    public boolean existAdresse(){
        return adresse != null;
    }

    /**
     * Ajouter une note dans le tableau des notes de l'étudiant
     * @param note la note à ajouter
     */
    public void addNote(double note){
        if (nbNotes < 5) {
            notes[nbNotes] = note;
            nbNotes++;
            System.out.println(nbNotes);
        }
    }
    /**
     * Vérifier l'appartenance à un groupe pour l'étudiant
     * @return <code>true</code> si l'étudiant appartient à un groupe, <code>false</code> sinon
     */
    public boolean existGroupe(){return groupe != null;}
}
