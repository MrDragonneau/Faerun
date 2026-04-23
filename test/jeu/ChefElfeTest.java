package jeu;

import jeu.guerrier.ChefElfe;
import jeu.guerrier.Guerrier;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ChefElfeTest {

    @Test
    void getForce() {
        Guerrier elfe = new ChefElfe();
        assertEquals(40, elfe.getForce(), "Un chef elfe multiplie par deux sa force par rapport à un elfe classique");
    }
}