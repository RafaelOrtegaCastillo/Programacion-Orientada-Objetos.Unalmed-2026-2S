package ejercicio8_4;

public enum Genero {
    MASCULINO("Masculino"),
    FEMENINO("Femenino");

    private final String etiqueta;

    Genero(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
