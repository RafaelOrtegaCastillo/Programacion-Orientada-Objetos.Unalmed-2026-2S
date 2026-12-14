package ejercicio8_5;

import javax.swing.*;
import java.awt.*;

public class VentanaHotel extends JFrame {

    private final Hotel hotel = new Hotel();
    private final JLabel lblDisponibles = new JLabel("", SwingConstants.CENTER);
    private final JLabel lblTarifas = new JLabel(
            "<html><center>Habitaciones 1 a 5: " + Hotel.formatearPesos(Hotel.PRECIO_BAJO)
                    + " por día<br>Habitaciones 6 a 10: " + Hotel.formatearPesos(Hotel.PRECIO_ALTO)
                    + " por día</center></html>", SwingConstants.CENTER);

    public VentanaHotel() {
        super("Hotel - Ingreso y salida de huéspedes");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setJMenuBar(crearBarraMenu());

        JPanel tarjetas = new JPanel(new GridLayout(2, 1, 0, 12));
        tarjetas.add(lblDisponibles);
        tarjetas.add(lblTarifas);
        lblDisponibles.setFont(lblDisponibles.getFont().deriveFont(Font.BOLD, 18f));

        JPanel raiz = new JPanel(new BorderLayout(10, 10));
        raiz.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        raiz.add(new JLabel("Use el menú Hotel para consultar habitaciones o registrar salidas.",
                SwingConstants.CENTER), BorderLayout.NORTH);
        raiz.add(tarjetas, BorderLayout.CENTER);
        setContentPane(raiz);

        actualizarResumen();
        setSize(560, 320);
        setLocationRelativeTo(null);
    }

    private JMenuBar crearBarraMenu() {
        JMenu menu = new JMenu("Hotel");
        menu.setMnemonic('H');

        JMenuItem consultar = new JMenuItem("Consultar habitaciones");
        consultar.addActionListener(e -> {
            new DialogoConsultaHabitaciones(this, hotel).setVisible(true);
            actualizarResumen();
        });

        JMenuItem salida = new JMenuItem("Salida de huéspedes");
        salida.addActionListener(e -> salidaHuespedes());

        JMenuItem salir = new JMenuItem("Salir");
        salir.addActionListener(e -> dispose());

        menu.add(consultar);
        menu.add(salida);
        menu.addSeparator();
        menu.add(salir);

        JMenuBar barra = new JMenuBar();
        barra.add(menu);
        return barra;
    }

    private void salidaHuespedes() {
        String texto = JOptionPane.showInputDialog(this,
                "Número de habitación a entregar (1 a 10):", "Salida de huéspedes",
                JOptionPane.QUESTION_MESSAGE);
        if (texto == null) {
            return;
        }
        try {
            int numero = Integer.parseInt(texto.trim());
            Habitacion h = hotel.buscar(numero);
            if (!h.estaOcupada()) {
                JOptionPane.showMessageDialog(this,
                        "La habitación " + numero + " no está ocupada.",
                        "Habitación no ocupada", JOptionPane.ERROR_MESSAGE);
                return;
            }
            new DialogoSalida(this, hotel, numero).setVisible(true);
            actualizarResumen();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un número de habitación válido.",
                    "Número incorrecto", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Número incorrecto", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarResumen() {
        lblDisponibles.setText("Habitaciones disponibles: " + hotel.cantidadDisponibles()
                + " de " + Hotel.NUMERO_HABITACIONES);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaHotel().setVisible(true));
    }
}
