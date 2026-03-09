package tp2.telephone;

public class Memoire {
    private String type;
    private int nombreGiga;

    Memoire(String type, int nombreGiga){
        this.type = type;
        this.nombreGiga = nombreGiga;
    }

    public String getType() {return type;}
    public int getNombreGiga() {return nombreGiga;}

    @Override
    public String toString(){
        return "["+  getType() + " " + getNombreGiga() +"G]";
    }
}
