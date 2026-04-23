package jeu;

import jeu.guerrier.Elfe;
import jeu.guerrier.Guerrier;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class ElfeTest {

    @Test
    void getForce() {
        Guerrier elfe = new Elfe();
        assertEquals(20, elfe.getForce(), "Un elfe multiplie par deux sa force par rapport à un guerrier classique");
    }
}