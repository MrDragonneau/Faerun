package tp2.contrainte;

public class TestContrainte {
    public static void main(String[] args) {
        Note note1 = new Note();
        Note note2 = new Note(10);
        Note note3 = new Note(-1);
        Note note4 = new Note(21);

        System.out.println(note1);
        System.out.println(note2);
        System.out.println(note3);
        System.out.println(note4);
    }
}
