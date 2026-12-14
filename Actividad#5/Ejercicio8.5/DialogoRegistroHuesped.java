package ejercicio8_5;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.Date;

public class DialogoRegistroHuesped extends JDialog {

    private final Hotel hotel;
    private final int numeroHabitacion;
    private boolean registrado = false;

    private final JSpinner spnFecha = new JSpinner(new SpinnerDateModel(new Date(), null, null, java.util.Calendar.DAY_OF_MONTH));
    private final JTextField txtNombre = new JTextField(20);
    private final JTextField txtApellidos = new JTextField(20);
    private final JTextField txtDocumento = new JTextField(20);

    public DialogoRegistroHuesped(JFrame owner, Hotel hotel, int numeroHabitacion) {
        super(owner, "Registro de huésped - Habitación " + numeroHabitacion, true);
        this.hotel = hotel;
        this.numeroHabitacion = numeroHabitacion;
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        spnFecha.setEditor(new JSpinner.DateEditor(spnFecha, "dd/MM/yyyy"));

        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBorder(BorderFactory.createEmptyBorder(12, 12, 6, 12));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.anchor = GridBagConstraints.WEST;
        agregarFila(formulario, c, 0, "Fecha de ingreso:", spnFecha);
        agregarFila(formulario, c, 1, "Nombre:", txtNombre);
        agregarFila(formulario, c, 2, "Apellidos:", txtApellidos);
        agregarFila(formulario, c, 3, "Documento de identidad:", txtDocumento);

        JLabel nota = new JLabel("Todos los campos son obligatorios.");
        nota.setFont(nota.getFont().deriveFont(Font.ITALIC, 11f));
        nota.setBorder(BorderFactory.createEmptyBorder(0, 12, 6, 12));

        JButton btnRegistrar = new JButton("Registrar ingreso");
        JButton btnCancelar = new JButton("Cancelar");
        btnRegistrar.addActionListener(e -> registrar());
        btnCancelar.addActionListener(e -> dispose());
        JPanel botones = new JPanel(new GridLayout(1, 2, 8, 0));
        botones.setBorder(BorderFactory.createEmptyBorder(0, 12, 12, 12));
        botones.add(btnRegistrar);
        botones.add(btnCancelar);

        setLayout(new BorderLayout());
        add(formulario, BorderLayout.NORTH);
        add(nota, BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);
        getRootPane().setDefaultButton(btnRegistrar);
        pack();
        setResizable(false);
        setLocationRelativeTo(owner);
    }

    private void registrar() {
        try {
            Huesped huesped = new Huesped(txtNombre.getText(), txtApellidos.getText(), txtDocumento.getText());
            LocalDate fecha = Fechas.aLocalDate((Date) spnFecha.getValue());
            hotel.registrarIngreso(numeroHabitacion, huesped, fecha);
            registrado = true;
            JOptionPane.showMessageDialog(this,
                    "Ingreso registrado: " + huesped + "\nHabitación " + numeroHabitacion
                            + " - fecha de ingreso " + fecha,
                    "Ingreso registrado", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Datos no válidos", JOptionPane.ERROR_MESSAGE);
        }
    }

    public boolean isRegistrado() {
        return registrado;
    }

    private static void agregarFila(JPanel p, GridBagConstraints c, int fila, String etiqueta, Component campo) {
        c.gridx = 0;
        c.gridy = fila;
        c.fill = GridBagConstraints.NONE;
        c.weightx = 0;
        p.add(new JLabel(etiqueta), c);
        c.gridx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        p.add(campo, c);
    }
}
