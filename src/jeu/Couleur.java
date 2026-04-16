package jeu;

public enum Couleur {
    BLEUE("bleue"),
    ROUGE("rouge");

    private String libelle;

    private Couleur(String libelle) {
        this.libelle = libelle;
    }

    @Override
    public String toString() {
        return libelle;
    }
}
