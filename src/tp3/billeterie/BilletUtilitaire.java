package tp3.billeterie;

import java.util.List;

public class BilletUtilitaire {

    public static double arrondir(double prix){
        return Math.floor(prix*100)/100.0;
    }

    public static void afficheTrajets(List<Trajet> trajets){
        System.out.println("------ Les trajets ------");
        for (Trajet i : trajets)
            System.out.println(i);
        System.out.println("");
    }

    public static void afficheBillets(List<Billet> billets){
        System.out.println("------ Les billets ------");
        for (Billet i : billets)
            System.out.println(i);
        System.out.println("");
    }
}
