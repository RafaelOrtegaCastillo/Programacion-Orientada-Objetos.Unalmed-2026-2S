package ejercicio6_4;

import java.util.function.Consumer;

public class PruebaExcepciones {

    public static void ejecutarMain(Consumer<String> salida) {

        try {
            salida.accept("Ingresando al primer try");
            double cociente = 10000 / 0;
            salida.accept("Después de la división: " + cociente);
        } catch (ArithmeticException e) {
            salida.accept("División por cero");
        } finally {
            salida.accept("Ingresando al primer finally");
        }

        try {
            salida.accept("Ingresando al segundo try");
            Object objeto = null;
            objeto.toString();
            salida.accept("Imprimiendo objeto");
        } catch (ArithmeticException e) {
            salida.accept("División por cero");
        } catch (Exception e) {
            salida.accept("Ocurrió una excepción");
        } finally {
            salida.accept("Ingresando al segundo finally");
        }
    }

    public static void ejecutarIndiceFueraDeLimite(Consumer<String> salida) {
        try {
            String texto = "Programación";
            char caracter = texto.charAt(14);
            salida.accept("Carácter obtenido: " + caracter);
        } catch (StringIndexOutOfBoundsException e) {
            salida.accept("Indice de string por fuera del límite");
        }
    }

    public static void ejecutarFormatoNumero(Consumer<String> salida) {
        try {
            int numero = Integer.parseInt("Número");
            salida.accept("Número convertido: " + numero);
        } catch (NumberFormatException e) {
            salida.accept("Excepción de formato de número");
        } finally {
            salida.accept("Ingresando al finally");
        }
    }
}
