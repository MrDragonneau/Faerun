package tp3.billeterie;

/**Classe billet réduit héritant de la classe billet permettant de réduire le prix des billets en fonction d'un taux compris entre 5.0% et 50.0%
 *
 */
public class BilletReduit extends Billet{
    private double tauxDeReduction;
    private final double TAUXMIN = 0.05;
    private final double TAUXMAX = 0.5;

    public BilletReduit(Trajet trajet, double prixAuKm, double tauxDeReduc){
        super(trajet, prixAuKm);
        setTauxDeReduction(tauxDeReduc);
    }

    public double getTauxDeReduction() {return tauxDeReduction;}
    public double getPrix() {return super.getPrix()*(1-tauxDeReduction);}


    public void setTauxDeReduction(double tauxDeReduction) {
        if (tauxDeReduction < TAUXMIN)
            this.tauxDeReduction = TAUXMIN;

        else if (tauxDeReduction > TAUXMAX)
            this.tauxDeReduction = TAUXMAX;

        else
            this.tauxDeReduction = tauxDeReduction;
    }

    @Override
    public String toString(){
        return "Billet Réduis : " + "[" +
                "Trajet : " + super.getDepart() + " -> " + super.getArrivee() + " (" + super.getDistance() + " km)" +
                "], prix : " + BilletUtilitaire.arrondir(getPrix()) + " euros, avec une réduction de " + tauxDeReduction*100 + "%";
    }
}