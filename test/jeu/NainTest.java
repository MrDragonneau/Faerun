package jeu;

import jeu.guerrier.Guerrier;
import jeu.guerrier.Nain;

import static org.junit.jupiter.api.Assertions.*;

class NainTest {

    @org.junit.jupiter.api.Test
    void subirDegats() {
        Guerrier nain = new Nain();
        nain.subirDegats(10);
        assertEquals(95, nain.getPointsDeVie(),"Les nains subissent uniquement la moitié des dégats infligés aux guerriers");
    }
}