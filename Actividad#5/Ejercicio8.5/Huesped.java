package ejercicio8_5;

public class Huesped {

    private final String nombre;
    private final String apellidos;
    private final String documento;

    public Huesped(String nombre, String apellidos, String documento) {
        this.nombre = requerido(nombre, "El nombre");
        this.apellidos = requerido(apellidos, "Los apellidos");
        String doc = requerido(documento, "El número de documento");
        if (!doc.matches("\\d{5,15}")) {
            throw new IllegalArgumentException("El número de documento debe tener entre 5 y 15 dígitos");
        }
        this.documento = doc;
    }

    public String getNombre() { return nombre; }
    public String getApellidos() { return apellidos; }
    public String getDocumento() { return documento; }

    @Override
    public String toString() {
        return nombre + " " + apellidos + " (documento " + documento + ")";
    }

    private static String requerido(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(campo + " es obligatorio");
        }
        return valor.trim();
    }
}
