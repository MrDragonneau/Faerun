package tp4;

public class Article {
    private String intitule;
    private double prix;
    private int stock;
    private final int  SEUIL =100;

    public Article(String intitule, double prix, int stock) throws IntituleException {
        setIntitule(intitule);
        setPrix(prix);
        setStock(stock);
    }

    public String getIntitule() {return intitule;}


    public void setIntitule(String intitule) throws IntituleException {
        if (intitule == null || intitule.isEmpty()) {
            throw new IntituleException("Un intitulé ne peut être null ou vide");
        }
        this.intitule = ArticleUtilitaire.capitalize(intitule);
    }


    public double getPrix(){return prix;}

    public double getPrix(int quantite){
        if (quantite>=SEUIL)
            return 0.9*prix;
        return prix;}

    public void setPrix(double prix) throws PrixException{
        if (prix <= 0)
            throw new PrixException("Un prix ne peut pas valoir zéro ou être négatif.");
        else
            this.prix = prix;}

    public int getStock(){return stock;}
    public void setStock(int stock){
        if (stock <= 0)
            System.out.println("Le stock ne peut pas commencer à zéro ou être négatif.");
        else
            this.stock = stock;
    }

    public boolean existQuantite(int quantite){return quantite<=stock;}
    public void removeQuantite(int quantite) throws StockException {
        if (!existQuantite(quantite))
            System.out.println("La quantité en paramètre n’est pas présente dans le stock.");
        else
            setStock(getStock()-quantite);
    }


}
