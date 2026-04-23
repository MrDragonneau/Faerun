package jeu.enumeration;

/**
 * Énumération de couleurs, rouge et bleu
 */
public enum Couleur {
    BLEUE("bleu"),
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
