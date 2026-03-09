package tp2.telephone;

import java.util.ArrayList;

public class TestTelephone {
    public static void main(String[] args) {
        Processeur proc1 = new Processeur("Octa-Core", 2.84);
        Processeur proc2 = new Processeur("Octa-Core", 3);
        ArrayList<Processeur> procs = new ArrayList<>();
        procs.add(proc1);
        procs.add(proc2);
        System.out.println("liste de proc dispo : " + procs);

        Memoire ram1 = new Memoire("LPDDR5", 4);
        Memoire ram2 = new Memoire("LPDDR5", 8);
        ArrayList<Memoire> rams = new ArrayList<>();
        rams.add(ram1);
        rams.add(ram2);
        System.out.println("liste de ram dispo : " + rams);

        Memoire sto1 = new Memoire("UFS Storage 3.1", 64);
        Memoire sto2 = new Memoire("UFS Storage 3.1", 128);
        Memoire sto3 = new Memoire("UFS Storage 3.1", 256);
        ArrayList<Memoire> stockages = new ArrayList<>();
        stockages.add(sto1);
        stockages.add(sto2);
        stockages.add(sto3);
        System.out.println("liste de stockage dispo : " + stockages);

        Ecran ecr1 = new Ecran("amoled", 5);
        Ecran ecr2 = new Ecran("amoled", 6);
        Ecran ecr3 = new Ecran("amoled", 7);
        ArrayList<Ecran> ecrs = new ArrayList<>();
        ecrs.add(ecr1);
        ecrs.add(ecr2);
        ecrs.add(ecr3);
        System.out.println("liste d'écrans dispo : " + ecrs);
        System.out.println("");

        Telephone telephone1 = new Telephone("Bas de gamme", proc1, sto1, ecr1);
        telephone1.addRam(ram1);
        System.out.println(telephone1);
        Telephone telephone2 = new Telephone("Bas de gamme +", proc1, sto2, ecr1);
        telephone2.addRam(ram1);
        telephone2.addRam(ram1);
        System.out.println(telephone2);
    }
}
