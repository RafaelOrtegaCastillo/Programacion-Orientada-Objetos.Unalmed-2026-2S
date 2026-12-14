package ejercicio8_5;

import java.time.LocalDate;

public class Factura {

    private final Huesped huesped;
    private final int numeroHabitacion;
    private final LocalDate fechaIngreso;
    private final LocalDate fechaSalida;
    private final long dias;
    private final double precioDia;

    Factura(Huesped huesped, int numeroHabitacion, LocalDate fechaIngreso,
            LocalDate fechaSalida, long dias, double precioDia) {
        this.huesped = huesped;
        this.numeroHabitacion = numeroHabitacion;
        this.fechaIngreso = fechaIngreso;
        this.fechaSalida = fechaSalida;
        this.dias = dias;
        this.precioDia = precioDia;
    }

    public double getTotal() {
        return dias * precioDia;
    }

    public Huesped getHuesped() { return huesped; }
    public int getNumeroHabitacion() { return numeroHabitacion; }
    public LocalDate getFechaIngreso() { return fechaIngreso; }
    public LocalDate getFechaSalida() { return fechaSalida; }
    public long getDias() { return dias; }
    public double getPrecioDia() { return precioDia; }
}
