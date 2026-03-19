package tp6.tabledoperation;

public enum OperationEnum {
    ADDITION("+"),
    SOUSTRACTION("-"),
    MULTIPLICATION("*");

    private String libelle;

    private OperationEnum(String libelle) {
        this.libelle = libelle;
    }

    @Override
    public String toString() {
        return libelle;
    }
}