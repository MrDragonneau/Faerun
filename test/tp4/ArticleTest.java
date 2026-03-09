package tp4;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class ArticleTest {

    @Test
    void getIntitule() throws IntituleException, PrixException {
        Article article1 = new Article("minuscule", 2.0, 10);
        assertEquals("Minuscule", article1.getIntitule(), "Un intitulé doit avoir la première lettre en Majuscule et le reste en minuscule");

        Article article2 = new Article("MAJUSCULE", 2.0, 10);
        assertEquals("Majuscule", article2.getIntitule(), "Un intitulé doit avoir la première lettre en Majuscule et le reste en minuscule");
    }

    @Test
    void setIntitule() throws IntituleException, PrixException {
        assertThrows(IntituleException.class, () -> {
            new Article(null, 2.0, 10);
        }, "Un intitulé ne peut pas être null.");

        assertThrows(IntituleException.class, () -> {
            new Article("", 2.0, 10);
        }, "Un intitulé ne peut pas être vide.");
    }

    @Test
    void getPrix() throws PrixException, IntituleException {
        Article article = new Article("test", 2.0, 110);
        assertEquals(2.0*0.9, article.getPrix(100),"Quand la quantité est supérieure à 100 le prix unitaire est réduis de 10%");
    }

    @Test
    void setPrix() {
        assertThrows(PrixException.class, () -> {
            new Article("test1", 0, 100);
            }, "un prix ne peut être = 0");

        assertThrows(PrixException.class, () -> {
            new Article("test2", -1, 100);
        }, "un prix ne peut être négatif");

    }

    @Test
    void existQuantite() throws PrixException, IntituleException {

    }

    @Test
    void removeQuantite() throws PrixException, IntituleException, StockException {

    }
}