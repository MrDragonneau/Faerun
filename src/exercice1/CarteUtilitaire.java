package exercice1;

public class CarteUtilitaire {
    
    
    /**
     * Affiche la carte sur le terminal
     * 
     * @param carte 
     */
    public static void printCarte(Carte carte) {
        
        // Afficher les menus
        System.out.println("***********MENUS***********");
        for (int i = 0; i < carte.getMenus().size(); i++)
            System.out.println(carte.getMenus().get(i).getDescription());
        System.out.println("");
        
        // Afficher les entrées
        System.out.println("**********ENTREES**********");
        for (int i = 0; i < carte.getEntrees().size(); i++)
            System.out.println(carte.getEntrees().get(i).getNom() + " - " + carte.getEntrees().get(i).getPrixDeVente() + " euros");
        System.out.println("");


        // Afficher les plats
        System.out.println("***********PLATS***********");
        for (int i = 0; i < carte.getPlatsPrincipaux().size(); i++)
            System.out.println(carte.getPlatsPrincipaux().get(i).getNom() + " - " + carte.getPlatsPrincipaux().get(i).getPrixDeVente() + " euros");
        System.out.println("");


        // Afficher les desserts
        System.out.println("**********DESSERTS*********");
        for (int i = 0; i < carte.getDesserts().size(); i++)
            System.out.println(carte.getDesserts().get(i).getNom() + " - " + carte.getDesserts().get(i).getPrixDeVente() + " euros");
        System.out.println("");

    }
    
    
    /**
     * 
     * Cette méthode renvoie l'entier le plus proche supérieur ou égal à l'argument
     * 
     * NE PAS MODIFIER
     * 
     * @param valeur
     * @return entier le plus proche supérieur ou égal à l'argument
     */
    public static double arrondi(double valeur) {
        return Math.ceil(valeur);
    }

    /**
     * Transforme la chaine de caractères passée en paramètre :
     * - Première lettre en majuscule
     * - Le reste en minuscule
     *
     * @param chaine de caractères
     *
     * @return chaine premier caractère majuscule suivi de minuscule
     */
    public static String capitalize(String chaine) {
        return chaine.substring(0,1).toUpperCase() + chaine.substring(1,chaine.length()).toLowerCase();
    }
}
