package tp3.billeterie;

/**Classe Billet possédant deux paramètres (trajet, prixAuKm)
 * permettant de lier un trajet et un prix au Km compris entre 0.1 et 2.0
 */
public class Billet {
    private double prixAuKm;
    private Trajet trajet;
    private final double PRIXKMMIN = 0.1;
    private final double PRIXKMMAX = 2.0;

    public Billet(Trajet trajet, double prixAuKm){
        setPrixAuKm(prixAuKm);
        this.trajet=trajet;
    }

    public String getDepart(){return trajet.getDepart();}
    public String getArrivee(){return trajet.getArrivee();}
    public int getDistance(){return trajet.getDistance();}
    public double getPrixAuKm(){return prixAuKm;}
    public double getPrix(){return prixAuKm*trajet.getDistance();}


    public void setPrixAuKm(double prixAuKm){
        if (prixAuKm < PRIXKMMIN)
            this.prixAuKm = PRIXKMMIN;

        else if (prixAuKm > PRIXKMMAX)
            this.prixAuKm = PRIXKMMAX;

        else
            this.prixAuKm = prixAuKm;
    }

    @Override
    public String toString(){
        return "Billet : " + "[" + trajet + "], prix : " + BilletUtilitaire.arrondir(getPrix()) + " euros";
    }
}
