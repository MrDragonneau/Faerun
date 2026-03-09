package tp2.telephone;

public class Ecran {
    private String type;
    private int taille;

    Ecran(String type, int taille){
        this.type=type;
        this.taille=taille;
    }

    public String getType(){return type;}
    public int getTaille() {return taille;}

    @Override
    public String toString() {
        return "ecran = [" + getType() + ", " + getTaille() + " pouces]";
    }
}
