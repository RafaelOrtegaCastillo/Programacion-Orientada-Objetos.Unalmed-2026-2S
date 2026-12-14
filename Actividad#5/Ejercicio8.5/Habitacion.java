package ejercicio8_5;

import java.time.LocalDate;

public class Habitacion {

    private final int numero;
    private final double precioDia;
    private Huesped huesped;
    private LocalDate fechaIngreso;

    public Habitacion(int numero, double precioDia) {
        this.numero = numero;
        this.precioDia = precioDia;
    }

    public boolean estaOcupada() {
        return huesped != null;
    }

    public String getEstado() {
        return estaOcupada() ? "No disponible" : "Disponible";
    }

    void ocupar(Huesped huesped, LocalDate fechaIngreso) {
        this.huesped = huesped;
        this.fechaIngreso = fechaIngreso;
    }

    void liberar() {
        this.huesped = null;
        this.fechaIngreso = null;
    }

    public int getNumero() { return numero; }
    public double getPrecioDia() { return precioDia; }
    public Huesped getHuesped() { return huesped; }
    public LocalDate getFechaIngreso() { return fechaIngreso; }
}
