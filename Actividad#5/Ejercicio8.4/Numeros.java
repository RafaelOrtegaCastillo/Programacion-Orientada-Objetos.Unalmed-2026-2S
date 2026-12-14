package ejercicio8_4;

public final class Numeros {

    private Numeros() {
    }

    public static double parsear(String texto, String campo) {
        if (texto == null) {
            throw new IllegalArgumentException(campo + " es obligatorio");
        }
        String t = texto.trim().replace("$", "").replace(" ", "");
        if (t.isEmpty()) {
            throw new IllegalArgumentException(campo + " es obligatorio (use 0 si no aplica)");
        }
        if (t.contains(",")) {

            t = t.replace(".", "").replace(",", ".");
        } else if (t.matches("\\d{1,3}(\\.\\d{3})+")) {

            t = t.replace(".", "");
        }
        try {
            double valor = Double.parseDouble(t);
            if (Double.isNaN(valor) || Double.isInfinite(valor)) {
                throw new NumberFormatException();
            }
            return valor;
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(campo + " debe ser un número, por ejemplo 1500000 o 1.500.000");
        }
    }
}
