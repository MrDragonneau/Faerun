package jeu;

/**
 * Exception de couleur permettant de gérer les guerriers sans couleur
 */
public class CouleurException extends RuntimeException {
    public CouleurException(String message) {
        super(message);
    }
}
