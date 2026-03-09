package tp4;

public class ArticleUtilitaire {
    public static String capitalize(String chaine){
        String first = chaine.substring(0,1).toUpperCase();
        return first + chaine.substring(1).toLowerCase();
    }
}
