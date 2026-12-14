package ejercicio6_7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EquipoMaratonProgramacion {

    public static final int MAXIMO_INTEGRANTES = 3;
    public static final int MINIMO_INTEGRANTES = 2;
    public static final int LONGITUD_MAXIMA_CAMPO = 20;

    private final String nombreEquipo;
    private final String universidad;
    private final String lenguajeProgramacion;
    private final Programador[] programadores;
    private int tamanoEquipo;

    public EquipoMaratonProgramacion(String nombreEquipo, String universidad,
                                     String lenguajeProgramacion) {
        this.nombreEquipo = requerido(nombreEquipo, "El nombre del equipo");
        this.universidad = requerido(universidad, "La universidad");
        this.lenguajeProgramacion = requerido(lenguajeProgramacion, "El lenguaje de programación");
        this.programadores = new Programador[MAXIMO_INTEGRANTES];
        this.tamanoEquipo = 0;
    }

    public boolean estaCompleto() {
        return tamanoEquipo == programadores.length;
    }

    public boolean cumpleMinimo() {
        return tamanoEquipo >= MINIMO_INTEGRANTES;
    }

    public void agregarIntegrante(String nombre, String apellidos) {
        String nombreValido = validarCampo(nombre, "El nombre");
        String apellidosValidos = validarCampo(apellidos, "Los apellidos");
        anadir(new Programador(nombreValido, apellidosValidos));
    }

    public void anadir(Programador programador) {
        if (estaCompleto()) {
            throw new IllegalStateException("El equipo está completo. No se pudo agregar programador.");
        }
        programadores[tamanoEquipo] = programador;
        tamanoEquipo++;
    }

    public static String validarCampo(String campo, String nombreCampo) {
        String valor = requerido(campo, nombreCampo);
        for (char c : valor.toCharArray()) {
            if (Character.isDigit(c)) {
                throw new IllegalArgumentException(nombreCampo + " no puede tener dígitos.");
            }
            if (!(Character.isLetter(c) || c == ' ' || c == '-' || c == '\'')) {
                throw new IllegalArgumentException(nombreCampo + " solo puede contener texto.");
            }
        }
        if (valor.length() >= LONGITUD_MAXIMA_CAMPO) {
            throw new IllegalArgumentException(nombreCampo
                    + " no puede tener 20 caracteres o más.");
        }
        return valor;
    }

    public List<Programador> getIntegrantes() {
        List<Programador> lista = new ArrayList<>();
        for (int i = 0; i < tamanoEquipo; i++) {
            lista.add(programadores[i]);
        }
        return Collections.unmodifiableList(lista);
    }

    public int getTamanoEquipo() {
        return tamanoEquipo;
    }

    public String getNombreEquipo() {
        return nombreEquipo;
    }

    public String getUniversidad() {
        return universidad;
    }

    public String getLenguajeProgramacion() {
        return lenguajeProgramacion;
    }

    private static String requerido(String valor, String nombreCampo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(nombreCampo + " no puede estar vacío.");
        }
        return valor.trim();
    }

    @Override
    public String toString() {
        return "Equipo: " + nombreEquipo
                + " | Universidad: " + universidad
                + " | Lenguaje: " + lenguajeProgramacion
                + " | Integrantes: " + tamanoEquipo + "/" + MAXIMO_INTEGRANTES;
    }
}
