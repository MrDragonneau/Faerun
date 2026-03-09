package tp2.universite;


public abstract class Personne {
    // attributs
    private String login;
    private String nom;
    private String prenom;
    private String adresse;

    // constructeur
    public Personne(String login, String prenom, String nom){
        setLogin(login);
        setNom(nom);
        setPrenom(prenom);
    }
    public Personne(String login, String prenom, String nom, String adresse){
        setLogin(login);
        setNom(nom);
        setPrenom(prenom);
        setAdresse(adresse);
    }

    // getters
    public String getLogin(){return login;}
    public String getNom(){return nom;}
    public String getPrenom(){return prenom;}
    public String getNomComplet(){return prenom + " " + nom;}
    public abstract String getMail();

    /**
     *
     * @return l'adresse d'une personne s'il en a une sinon "aucune"
     */
    public String getAdresse(){
        if(existAdresse())
            return adresse;
        else
            return "aucune";
    }


    //setters
    public void setLogin(String login){this.login = login.toLowerCase();}
    public void setNom(String nom) {this.nom = UniversiteUtilitaire.capitalize(nom);}
    public void setPrenom(String prenom) {this.prenom = UniversiteUtilitaire.capitalize(prenom);}
    public void setAdresse(String adresse) {this.adresse = adresse;}

    //autres méthodes
    /**
     * Vérifier l'existence d'une adresse pour l'étudiant
     * @return <code>true</code> si l'étudiant à une adresse, <code>false</code> sinon
     */
    public boolean existAdresse(){
        return adresse != null && !adresse.isEmpty();
    }
}
