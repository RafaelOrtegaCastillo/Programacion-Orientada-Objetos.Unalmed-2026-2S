package ejercicio8_4;

public class Empleado {

    private final String nombre;
    private final String apellidos;
    private final Cargo cargo;
    private final Genero genero;
    private final double salarioDia;
    private final int diasTrabajados;
    private final double otrosIngresos;
    private final double pagoSalud;
    private final double aportePensiones;

    public Empleado(String nombre, String apellidos, Cargo cargo, Genero genero,
                    double salarioDia, int diasTrabajados, double otrosIngresos,
                    double pagoSalud, double aportePensiones) {
        this.nombre = requerido(nombre, "El nombre");
        this.apellidos = requerido(apellidos, "Los apellidos");
        if (cargo == null) {
            throw new IllegalArgumentException("Debe seleccionar un cargo");
        }
        if (genero == null) {
            throw new IllegalArgumentException("Debe seleccionar un género");
        }
        if (diasTrabajados < 1 || diasTrabajados > 31) {
            throw new IllegalArgumentException("Los días trabajados deben estar entre 1 y 31");
        }
        this.cargo = cargo;
        this.genero = genero;
        this.salarioDia = noNegativo(salarioDia, "El salario por día");
        this.diasTrabajados = diasTrabajados;
        this.otrosIngresos = noNegativo(otrosIngresos, "Los otros ingresos");
        this.pagoSalud = noNegativo(pagoSalud, "El pago por salud");
        this.aportePensiones = noNegativo(aportePensiones, "El aporte a pensiones");
    }

    public double calcularSalarioMensual() {
        return diasTrabajados * salarioDia + otrosIngresos - pagoSalud - aportePensiones;
    }

    public String getNombre() { return nombre; }
    public String getApellidos() { return apellidos; }
    public Cargo getCargo() { return cargo; }
    public Genero getGenero() { return genero; }
    public double getSalarioDia() { return salarioDia; }
    public int getDiasTrabajados() { return diasTrabajados; }
    public double getOtrosIngresos() { return otrosIngresos; }
    public double getPagoSalud() { return pagoSalud; }
    public double getAportePensiones() { return aportePensiones; }

    private static String requerido(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(campo + " no puede estar vacío");
        }
        return valor.trim();
    }

    private static double noNegativo(double valor, String campo) {
        if (valor < 0 || Double.isNaN(valor)) {
            throw new IllegalArgumentException(campo + " no puede ser negativo");
        }
        return valor;
    }
}
