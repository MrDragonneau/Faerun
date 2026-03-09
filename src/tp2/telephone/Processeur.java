package tp2.telephone;

public class Processeur {
    private String libelle;
    private double frequence;

    Processeur(String libelle, double frequence){
        this.libelle = libelle;
        this.frequence = frequence;
    }

    public String getLibelle(){return libelle;}
    public double getFrequence() {return frequence;}

    @Override
    public String toString(){
        return "processeur = " + getLibelle() +"("+  getFrequence() +"GHz)";
    }
}
