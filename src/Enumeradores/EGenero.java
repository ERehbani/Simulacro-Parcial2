package Enumeradores;

public enum EGenero {
    RPG("Role play game"),
    TERROR("Terror"),
    FULBO("Fulbito");

    private final String value;

    EGenero(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
