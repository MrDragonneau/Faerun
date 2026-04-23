package jeu;

import jeu.guerrier.ChefNain;
import jeu.guerrier.Guerrier;

import static org.junit.jupiter.api.Assertions.*;

class ChefNainTest {

    @org.junit.jupiter.api.Test
    void subirDegats() {
        Guerrier nain = new ChefNain();
        nain.subirDegats(20);
        assertEquals(95, nain.getPointsDeVie(),"Les chefs nains subissent uniquement la moitié des dégats infligés au nains");
    }
}