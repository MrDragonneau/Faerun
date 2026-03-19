package tp5.dalton;

import java.util.Comparator;

public class ComparateurTaille implements Comparator<Dalton> {

    @Override
    public int compare(Dalton d1, Dalton d2) {
        if ((d1.getTaille() == Taille.PETIT && d2.getTaille() != Taille.PETIT) ||
                (d1.getTaille() == Taille.MOYEN && d2.getTaille() == Taille.GRAND))
            return -1;
        else if (d1.getTaille() == d2.getTaille())
            return 0;
        else //if ((d1.getTaille() == Taille.GRAND && d2.getTaille() != Taille.GRAND) ||
//                (d1.getTaille() == Taille.MOYEN && d2.getTaille() == Taille.PETIT))
            return 1;
    }

}
