package tp5.collection;

import java.util.ArrayList;
import java.util.Iterator;

public class TestIterator {
    public static void main(String[] args) {
        // Création d'une liste d'entiers
        ArrayList<Integer> premiereListeDEntiers = new ArrayList<>();
        premiereListeDEntiers.add(5);
        premiereListeDEntiers.add(1);
        premiereListeDEntiers.add(10);
        premiereListeDEntiers.add(3);
        premiereListeDEntiers.add(20);
        premiereListeDEntiers.add(5);

    // Création d'une deuxième liste d'entiers
        ArrayList<Integer> deuxiemeListeDEntiers = new ArrayList<>(premiereListeDEntiers);

    // Création d'une deuxième liste d'entiers
        ArrayList<Integer> troisiemeListeDEntiers = new ArrayList<>(premiereListeDEntiers);

    // Affichage de la première liste d'entiers
        CollectionUtilitaire.afficheCollection("Première liste d'entiers :", premiereListeDEntiers);

    // Enlever les entiers inferieurs à 10 dans la 1ère liste d'entiers en utilisant un FOR
//        for (int i = 0; i < premiereListeDEntiers.size(); i++){
//            if (premiereListeDEntiers.get(i) < 10)
//                premiereListeDEntiers.remove(i);
//        }

        for (Iterator i = premiereListeDEntiers.iterator(); i.hasNext(); ) {
            if ((int)i.next() < 10)
                i.remove();
        }

    // Affichage de la liste première d'entiers après filtre
        CollectionUtilitaire.afficheCollection("Première liste d'entiers après filtre :", premiereListeDEntiers);

    // Affichage de la deuxième liste d'entiers
        CollectionUtilitaire.afficheCollection("Deuxième liste d'entiers :", deuxiemeListeDEntiers);

    // Enlever les entiers inferieurs à 10 dans la 2ème liste d'entiers en utilisant un WHILE
//        int i = 0;
//        while (i < deuxiemeListeDEntiers.size()) {
//            if (deuxiemeListeDEntiers.get(i) < 10)
//                deuxiemeListeDEntiers.remove(i);
//            i++;
//        }
        Iterator y = deuxiemeListeDEntiers.iterator();
        while (y.hasNext()){
            if ((int)y.next() < 10)
                y.remove();
        }

    // Affichage de la 2ème liste d'entiers après filtre
        CollectionUtilitaire.afficheCollection("Deuxième liste d'entiers après filtre :", deuxiemeListeDEntiers);

    // Affichage de la troisième liste d'entiers
        CollectionUtilitaire.afficheCollection("Troisième liste d'entiers :", troisiemeListeDEntiers);

    // Enlever les entiers inferieurs à 10 dans la 1ère liste d'entiers en utilisant un FOR
        for (Iterator i = troisiemeListeDEntiers.iterator(); i.hasNext(); ) {
            if ((int)i.next() < 10)
                i.remove();
        }
    // Affichage de la 2ème liste d'entiers après filtre
        CollectionUtilitaire.afficheCollection("Troisième liste d'entiers après filtre :", troisiemeListeDEntiers);


    }
}
