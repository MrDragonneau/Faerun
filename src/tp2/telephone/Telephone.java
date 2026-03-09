package tp2.telephone;

import java.util.ArrayList;

public class Telephone {
    //attributs
    private String libelle;
    private Processeur processeur;
    private Memoire stockage;
    private Ecran ecran;
    private ArrayList<Memoire> ram;

    //constructeurs
    public Telephone(String libelle, Processeur processeur, Memoire stockage, Ecran ecran){
        this.libelle = libelle;
        this.processeur =processeur;
        this.stockage = stockage;
        this.ecran=ecran;
        this.ram = new ArrayList<Memoire>();
    }
    //getters
    public void addRam(Memoire ram){this.ram.add(ram);}

    public int getNombreGigaRam(){
        int som = 0;
        for (int i =0; i<ram.size(); i++){
            som += ram.get(i).getNombreGiga();
        }
        return som;
    }


    //autres méthodes
    @Override
    public String toString(){
        return libelle + ", " + processeur.toString() +
                ", Ram = " + getNombreGigaRam() + "Giga " + ram.toString()  +
                ", Stockage = " + stockage.toString()  +
                ", " + ecran.toString();
    }
}
