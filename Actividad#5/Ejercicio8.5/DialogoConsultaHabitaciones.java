package ejercicio8_5;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DialogoConsultaHabitaciones extends JDialog {

    private final Hotel hotel;
    private final JFrame owner;
    private final JTextField txtNumero = new JTextField(5);

    public DialogoConsultaHabitaciones(JFrame owner, Hotel hotel) {
        super(owner, "Consultar habitaciones", true);
        this.owner = owner;
        this.hotel = hotel;
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        DefaultTableModel modelo = new DefaultTableModel(
                new Object[]{"Habitación", "Precio por día", "Estado"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        for (Habitacion h : hotel.getHabitaciones()) {
            modelo.addRow(new Object[]{h.getNumero(), Hotel.formatearPesos(h.getPrecioDia()), h.getEstado()});
        }
        JTable tabla = new JTable(modelo);
        tabla.setRowHeight(22);

        JButton btnSeleccionar = new JButton("Ocupar habitación");
        JButton btnCerrar = new JButton("Cerrar");
        btnSeleccionar.addActionListener(e -> seleccionar());
        btnCerrar.addActionListener(e -> dispose());

        JPanel entrada = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        entrada.add(new JLabel("Número de habitación a ocupar:"));
        entrada.add(txtNumero);
        entrada.add(btnSeleccionar);

        JPanel botones = new JPanel(new GridLayout(1, 1));
        botones.add(btnCerrar);

        JPanel sur = new JPanel(new BorderLayout());
        sur.add(entrada, BorderLayout.CENTER);
        sur.add(botones, BorderLayout.SOUTH);

        JPanel raiz = new JPanel(new BorderLayout(8, 8));
        raiz.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        raiz.add(new JScrollPane(tabla), BorderLayout.CENTER);
        raiz.add(sur, BorderLayout.SOUTH);
        setContentPane(raiz);
        getRootPane().setDefaultButton(btnSeleccionar);

        setSize(520, 380);
        setLocationRelativeTo(owner);
    }

    private void seleccionar() {
        int numero;
        try {
            numero = Integer.parseInt(txtNumero.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un número de habitación válido.",
                    "Número incorrecto", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            Habitacion h = hotel.buscar(numero);
            if (h.estaOcupada()) {
                JOptionPane.showMessageDialog(this,
                        "La habitación " + numero + " está ocupada (No disponible).",
                        "Habitación ocupada", JOptionPane.ERROR_MESSAGE);
                return;
            }
            DialogoRegistroHuesped registro = new DialogoRegistroHuesped(owner, hotel, numero);
            registro.setVisible(true);
            if (registro.isRegistrado()) {
                dispose();
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Número incorrecto", JOptionPane.ERROR_MESSAGE);
        }
    }
}
