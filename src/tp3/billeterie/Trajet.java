package tp3.billeterie;

/**Classe trajet possédant trois paramètres (String depart, String arrivee, int distance)
 * permettant de créer des trajets entre 5Km et 2000Km avec une ville de départ et une ville d'arrivée
 */
public class Trajet {

    private String depart;
    private String arrivee;
    private int distance;
    private final int DISTMIN = 5;
    private final int DISTMAX = 2000;



    public Trajet(String depart, String arrivee, int distance){
        setDepart(depart);
        setArrivee(arrivee);
        setDistance(distance);
    }

    public String getDepart(){return depart;}
    public String getArrivee(){return arrivee;}
    public int getDistance() {return distance;}

    public void setDepart(String depart){this.depart = depart.toUpperCase();}
    public void setArrivee(String arrivee) {this.arrivee = arrivee.toUpperCase();}
    public void setDistance(int distance) {
        if (distance < DISTMIN)
            this.distance = DISTMIN;

        else if (distance > DISTMAX)
            this.distance = DISTMAX;

        else
            this.distance = distance;
    }

    @Override
    public String toString(){
        return "Trajet : " + depart + " -> " + arrivee + " (" + distance + " km)";
    }
}
