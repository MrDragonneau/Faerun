package exercice1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PlatTest {

    @Test
    void getNom() throws PlatException{
        Plat plat = new Plat("nom", 8);
        assertEquals("Nom", plat.getNom(), "La méthode getNom() doit renvoyer le nom du plat");
    }

    @Test
    void getCoutDeFabrication() {
    }

    @Test
    void getPrixDeVente() {
    }
}