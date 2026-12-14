package ejercicio6_5;

public class Vendedor {

    private static final int EDAD_MINIMA = 18;
    private static final int EDAD_MAXIMA = 120;

    private final String nombre;
    private final String apellidos;
    private final int edad;

    public Vendedor(String nombre, String apellidos, int edad) {
        if (nombre == null || nombre.isBlank() || apellidos == null || apellidos.isBlank()) {
            throw new IllegalArgumentException("El nombre y los apellidos no pueden estar vacíos");
        }
        verificarEdad(edad);
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
    }

    public static void verificarEdad(int edad) {
        if (edad < 0 || edad > EDAD_MAXIMA) {
            throw new IllegalArgumentException("La edad no puede ser negativa ni mayor a 120");
        }
        if (edad < EDAD_MINIMA) {
            throw new IllegalArgumentException("El vendedor debe ser mayor de 18 años");
        }
    }

    public void imprimir() {
        System.out.println(this);
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public int getEdad() {
        return edad;
    }

    @Override
    public String toString() {
        return "Nombre del vendedor = " + nombre + "\n"
                + "Apellidos del vendedor = " + apellidos + "\n"
                + "Edad del vendedor = " + edad;
    }
}
