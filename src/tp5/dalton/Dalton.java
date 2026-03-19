package tp5.dalton;

import java.util.Comparator;

public class Dalton  implements Comparable<Dalton> {
    private Taille taille;
    private String nom;

    public Dalton(String nom, Taille taille){
        this.nom = nom;
        this.taille = taille;
    }

    public String getNom(){return nom;}
    public Taille getTaille() {return taille;}

    public static final Comparator<Dalton> comparateurNomSolution2 = new Comparator<Dalton>() {

        @Override
        public int compare(Dalton d1, Dalton d2) {
            if (d1.getNom().compareTo(d2.getNom()) == 0)
                return 0;
            else
                return d1.getNom().compareTo(d2.getNom());
        }
    };

    @Override
    public String toString(){
        return nom + "(" + taille + ")";
    }

    @Override
    public int compareTo(Dalton d){
        if ((taille == Taille.PETIT && d.getTaille() != Taille.PETIT) ||
                (taille == Taille.MOYEN && d.getTaille() == Taille.GRAND))
            return -1;
        else if (taille == d.getTaille()){
            if (nom.compareTo(d.getNom()) == 0)
                return 0;
            else
                return nom.compareTo(d.getNom());
        }
        else //if ((d1.getTaille() == Taille.GRAND && d2.getTaille() != Taille.GRAND) ||
//                (d1.getTaille() == Taille.MOYEN && d2.getTaille() == Taille.PETIT))
            return 1;
    }

}
