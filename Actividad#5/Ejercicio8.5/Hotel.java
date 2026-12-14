package ejercicio8_5;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class Hotel {

    public static final int NUMERO_HABITACIONES = 10;
    public static final double PRECIO_BAJO = 120_000;
    public static final double PRECIO_ALTO = 160_000;

    private final Habitacion[] habitaciones = new Habitacion[NUMERO_HABITACIONES];

    public Hotel() {
        for (int i = 1; i <= NUMERO_HABITACIONES; i++) {
            double precio = (i <= 5) ? PRECIO_BAJO : PRECIO_ALTO;
            habitaciones[i - 1] = new Habitacion(i, precio);
        }
    }

    public List<Habitacion> getHabitaciones() {
        List<Habitacion> lista = new ArrayList<>();
        Collections.addAll(lista, habitaciones);
        return Collections.unmodifiableList(lista);
    }

    public Habitacion buscar(int numero) {
        if (numero < 1 || numero > NUMERO_HABITACIONES) {
            throw new IllegalArgumentException(
                    "Número de habitación incorrecto. Debe estar entre 1 y " + NUMERO_HABITACIONES + ".");
        }
        return habitaciones[numero - 1];
    }

    public void registrarIngreso(int numero, Huesped huesped, LocalDate fechaIngreso) {
        Habitacion h = buscar(numero);
        if (h.estaOcupada()) {
            throw new IllegalStateException("La habitación " + numero + " ya está ocupada.");
        }
        if (huesped == null || fechaIngreso == null) {
            throw new IllegalArgumentException("Huésped y fecha de ingreso son obligatorios.");
        }
        h.ocupar(huesped, fechaIngreso);
    }

    public Factura calcularSalida(int numero, LocalDate fechaSalida) {
        Habitacion h = buscar(numero);
        if (!h.estaOcupada()) {
            throw new IllegalStateException("La habitación " + numero + " no está ocupada.");
        }
        if (fechaSalida == null || !fechaSalida.isAfter(h.getFechaIngreso())) {
            throw new IllegalArgumentException(
                    "La fecha de salida debe ser mayor a la fecha de ingreso ("
                            + h.getFechaIngreso().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                            + ").");
        }
        long dias = ChronoUnit.DAYS.between(h.getFechaIngreso(), fechaSalida);
        return new Factura(h.getHuesped(), numero, h.getFechaIngreso(), fechaSalida, dias, h.getPrecioDia());
    }

    public void registrarSalida(int numero) {
        Habitacion h = buscar(numero);
        if (!h.estaOcupada()) {
            throw new IllegalStateException("La habitación " + numero + " no está ocupada.");
        }
        h.liberar();
    }

    public int cantidadDisponibles() {
        int n = 0;
        for (Habitacion h : habitaciones) {
            if (!h.estaOcupada()) n++;
        }
        return n;
    }

    public static String formatearPesos(double valor) {
        NumberFormat f = NumberFormat.getIntegerInstance(Locale.forLanguageTag("es-CO"));
        return "$ " + f.format(valor);
    }
}
