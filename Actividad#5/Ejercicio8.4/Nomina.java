package ejercicio8_4;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public class Nomina {

    public static final String NOMBRE_ARCHIVO = "Nómina.txt";

    private final List<Empleado> empleados = new ArrayList<>();

    public void agregar(Empleado empleado) {
        empleados.add(Objects.requireNonNull(empleado, "El empleado no puede ser nulo"));
    }

    public List<Empleado> getEmpleados() {
        return Collections.unmodifiableList(empleados);
    }

    public boolean estaVacia() {
        return empleados.isEmpty();
    }

    public double calcularTotal() {
        double total = 0;
        for (Empleado e : empleados) {
            total += e.calcularSalarioMensual();
        }
        return total;
    }

    public String generarTexto() {
        StringBuilder sb = new StringBuilder();
        sb.append("NÓMINA DE LA EMPRESA").append(System.lineSeparator());
        sb.append("=".repeat(60)).append(System.lineSeparator());
        int i = 1;
        for (Empleado e : empleados) {
            sb.append(i++).append(". ").append(e.getNombre()).append(' ').append(e.getApellidos())
              .append(System.lineSeparator());
            sb.append("   Cargo: ").append(e.getCargo())
              .append(" | Género: ").append(e.getGenero()).append(System.lineSeparator());
            sb.append("   Salario por día: ").append(formatear(e.getSalarioDia()))
              .append(" | Días trabajados: ").append(e.getDiasTrabajados()).append(System.lineSeparator());
            sb.append("   Otros ingresos: ").append(formatear(e.getOtrosIngresos()))
              .append(" | Pago salud: ").append(formatear(e.getPagoSalud()))
              .append(" | Aporte pensiones: ").append(formatear(e.getAportePensiones()))
              .append(System.lineSeparator());
            sb.append("   Sueldo mensual: ").append(formatear(e.calcularSalarioMensual()))
              .append(System.lineSeparator()).append(System.lineSeparator());
        }
        sb.append("=".repeat(60)).append(System.lineSeparator());
        sb.append("TOTAL DE LA NÓMINA: ").append(formatear(calcularTotal())).append(System.lineSeparator());
        return sb.toString();
    }

    public File guardar(File carpeta) throws IOException {
        if (carpeta == null || !carpeta.isDirectory()) {
            throw new IOException("Debe seleccionar una carpeta válida");
        }
        File archivo = new File(carpeta, NOMBRE_ARCHIVO);
        try (Writer w = new OutputStreamWriter(new FileOutputStream(archivo), StandardCharsets.UTF_8)) {
            w.write(generarTexto());
        }
        return archivo;
    }

    public static String formatear(double valor) {
        NumberFormat f = NumberFormat.getNumberInstance(Locale.forLanguageTag("es-CO"));
        f.setMinimumFractionDigits(2);
        f.setMaximumFractionDigits(2);
        return f.format(valor);
    }
}
