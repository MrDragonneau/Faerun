package tp5.collection;

import java.util.Collection;
import java.util.Iterator;

public class CollectionUtilitaire {

    public static void afficheCollection(String message, Collection<Integer> collection){
        System.out.println(message);
        Iterator itr = collection.iterator();
        while (itr.hasNext()) {
            Integer str = (int) itr.next();
            System.out.println(str + " ");
        }
    }
}
