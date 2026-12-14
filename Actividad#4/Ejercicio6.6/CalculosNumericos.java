package ejercicio6_6;

public final class CalculosNumericos {

    private CalculosNumericos() {

    }

    public static double logaritmoNeperiano(double valor) {
        validarPositivo(valor);
        return Math.log(valor);
    }

    public static double raizCuadrada(double valor) {
        validarPositivo(valor);
        return Math.sqrt(valor);
    }

    public static double pendiente(double x1, double y1, double x2, double y2) {
        if (x1 == x2) {
            throw new ArithmeticException("La recta es vertical: la pendiente no está definida");
        }
        return (y2 - y1) / (x2 - x1);
    }

    public static double[] puntoMedio(double x1, double y1, double x2, double y2) {
        return new double[]{(x1 + x2) / 2.0, (y1 + y2) / 2.0};
    }

    public static double[] raicesCuadraticas(double a, double b, double c) {
        if (a == 0) {
            throw new ArithmeticException("No es una ecuación cuadrática: a no puede ser 0");
        }
        double discriminante = b * b - 4 * a * c;
        if (discriminante < 0) {
            return new double[0];
        }
        double raiz = Math.sqrt(discriminante);
        return new double[]{(-b + raiz) / (2 * a), (-b - raiz) / (2 * a)};
    }

    public static String convertirABase(long numero, long base) {
        if (base < 2 || base > 36) {
            throw new IllegalArgumentException("La base debe estar entre 2 y 36");
        }
        return Long.toString(numero, (int) base).toUpperCase();
    }

    private static void validarPositivo(double valor) {

        if (!(valor > 0)) {
            throw new ArithmeticException("El valor debe ser un número positivo");
        }
    }
}
