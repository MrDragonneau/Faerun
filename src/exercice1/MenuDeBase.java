package exercice1;

public class MenuDeBase {
    private String nom;
    private Plat entree;
    private Plat platPrincipal;

    /**
     * Méthode permettant de construire un menu de base composé d'un nom de type String, d'une entrée de type Plat et d'un plat principal de type Plat
     * @param nom
     * @param entree
     * @param platPrincipal
     */
    public MenuDeBase(String nom, Plat entree, Plat platPrincipal) {
        this.nom = nom;
        this.entree = entree;
        this.platPrincipal = platPrincipal;
    }

    public String getNom() {
        return nom;
    }
    public Plat getEntree() {
        return entree;
    }
    public Plat getPlatPrincipal() {
        return platPrincipal;
    }

    protected double getPrixDeVenteAvantRemise(){
        return entree.getPrixDeVente() + platPrincipal.getPrixDeVente();
    }

    /**
     * Méthode permettant de retourner le prix du menu basé sur le prix de
     * vente avant remise auquel on applique une remise de 20%
     *
     * @return prixDeVente = prixDeVenteAvantRemise * 0,8. : <code>double</code>
     */
    public double getPrixDeVente(){
        return CarteUtilitaire.arrondi(getPrixDeVenteAvantRemise()*0.8);
    }
    public String getDescription(){return "Menu : " + nom + " - " + getPrixDeVente() + " euros" + "\n\tEntrée : " + entree.getNom() + "\n\tPlat principal : " + platPrincipal.getNom();}
}
