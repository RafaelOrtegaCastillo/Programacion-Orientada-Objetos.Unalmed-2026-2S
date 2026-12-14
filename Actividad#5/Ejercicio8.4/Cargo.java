package ejercicio8_4;

public enum Cargo {
    DIRECTIVO("Directivo"),
    ESTRATEGICO("Estratégico"),
    OPERATIVO("Operativo");

    private final String etiqueta;

    Cargo(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
