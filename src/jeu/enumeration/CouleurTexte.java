package jeu.enumeration;

/**
 * Énumération de style bash pour ajouter des couleurs à l'affichage
 */
public enum CouleurTexte {
    BASE("\033[0m"),
    ROUGE("\033[0;31m"),
    BLEU("\033[0;34m"),
    BLANC("\033[0;97m"),
    SOULIGNER_BLANC("\033[4;97m"),
    SOULIGNER_VERT("\033[4;32m");

    private final String code;

    CouleurTexte(String code) {
        this.code = code;
    }

    @Override
    public String toString() {
        return code;
    }
}
