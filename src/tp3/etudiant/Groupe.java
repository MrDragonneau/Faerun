package tp3.etudiant;

import java.util.Collection;
import java.util.Objects;
import java.util.TreeSet;


public class Groupe {
    private String libelle;
    private TreeSet<Etudiant> etudiants = new TreeSet<>();

    public Groupe (String libelle){
       setLibelle(libelle);
    }

    public String getLibelle(){return libelle;}

    public void setLibelle(String libelle) {this.libelle = libelle;}

    public void addEtudiant(Etudiant etudiant){
        if (!containsEtudiant(etudiant)) {
            etudiants.add(etudiant);
            etudiant.setGroupe(this);
        }
    };
    public void removeEtudiant(Etudiant etudiant){
        if (etudiants.remove(etudiant)) {
            etudiant.setGroupe(null);
        }
    };

    public boolean containsEtudiant(Etudiant etudiant){
        if (etudiants.contains(etudiant))
            return true;
        else
            return false;
    };

    public Collection<Etudiant> getEtudiants(){
        return etudiants;
    };
}
