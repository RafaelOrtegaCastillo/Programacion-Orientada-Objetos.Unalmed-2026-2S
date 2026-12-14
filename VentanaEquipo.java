package ejercicio6_7;

import javax.swing.*;
import java.awt.*;

public class VentanaEquipo extends JFrame {

    private final JTextField txtNombreEquipo = new JTextField(18);
    private final JTextField txtUniversidad = new JTextField(18);
    private final JTextField txtLenguaje = new JTextField(18);

    private final JTextField txtNombre = new JTextField(18);
    private final JTextField txtApellidos = new JTextField(18);

    private final DefaultListModel<String> modeloIntegrantes = new DefaultListModel<>();
    private final JLabel lblEstado = new JLabel("Primero cree el equipo.");

    private EquipoMaratonProgramacion equipo;

    public VentanaEquipo() {
        super("Ejercicio 6.7 - Equipo de maratón de programación");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel raiz = new JPanel(new BorderLayout(10, 10));
        raiz.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        raiz.add(crearPanelEquipo(), BorderLayout.NORTH);
        raiz.add(crearPanelIntegrantes(), BorderLayout.CENTER);
        raiz.add(lblEstado, BorderLayout.SOUTH);
        setContentPane(raiz);

        habilitarIntegrantes(false);
        pack();
        setLocationRelativeTo(null);
    }

    private JPanel crearPanelEquipo() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("1. Datos del equipo"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 6, 4, 6);
        c.anchor = GridBagConstraints.WEST;

        agregarCampo(panel, c, 0, "Nombre del equipo:", txtNombreEquipo);
        agregarCampo(panel, c, 1, "Universidad:", txtUniversidad);
        agregarCampo(panel, c, 2, "Lenguaje de programación:", txtLenguaje);

        JButton btnCrear = new JButton("Crear equipo");
        btnCrear.addActionListener(e -> crearEquipo());
        c.gridx = 0;
        c.gridy = 3;
        c.gridwidth = 2;
        c.anchor = GridBagConstraints.CENTER;
        panel.add(btnCrear, c);
        return panel;
    }

    private JPanel crearPanelIntegrantes() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createTitledBorder("2. Integrantes del equipo (máximo 3, mínimo 2)"));

        JPanel formulario = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 6, 4, 6);
        c.anchor = GridBagConstraints.WEST;

        agregarCampo(formulario, c, 0, "Nombre:", txtNombre);
        agregarCampo(formulario, c, 1, "Apellidos:", txtApellidos);

        JButton btnAnadir = new JButton("Añadir integrante");
        btnAnadir.addActionListener(e -> anadirIntegrante());
        txtApellidos.addActionListener(e -> anadirIntegrante());
        c.gridx = 0;
        c.gridy = 2;
        c.gridwidth = 2;
        c.anchor = GridBagConstraints.CENTER;
        formulario.add(btnAnadir, c);

        JList<String> lista = new JList<>(modeloIntegrantes);
        lista.setEnabled(false);

        panel.add(formulario, BorderLayout.NORTH);
        panel.add(new JScrollPane(lista), BorderLayout.CENTER);
        panel.setPreferredSize(new Dimension(420, 260));
        return panel;
    }

    private void agregarCampo(JPanel panel, GridBagConstraints c, int fila,
                              String etiqueta, JTextField campo) {
        c.gridwidth = 1;
        c.gridx = 0;
        c.gridy = fila;
        c.weightx = 0;
        c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel(etiqueta), c);

        c.gridx = 1;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        panel.add(campo, c);
    }

    private void crearEquipo() {
        try {
            equipo = new EquipoMaratonProgramacion(
                    txtNombreEquipo.getText(), txtUniversidad.getText(), txtLenguaje.getText());
            modeloIntegrantes.clear();
            habilitarIntegrantes(true);
            actualizarEstado("Equipo creado. Ahora añada los integrantes.");
        } catch (IllegalArgumentException ex) {
            mostrarError(ex.getMessage());
        }
    }

    private void anadirIntegrante() {
        if (equipo == null) {
            mostrarError("Primero debe crear el equipo.");
            return;
        }
        try {
            equipo.agregarIntegrante(txtNombre.getText(), txtApellidos.getText());
            modeloIntegrantes.addElement(equipo.getIntegrantes()
                    .get(equipo.getTamanoEquipo() - 1).toString());
            txtNombre.setText("");
            txtApellidos.setText("");
            txtNombre.requestFocusInWindow();
            actualizarEstado("Integrante añadido.");
        } catch (IllegalArgumentException | IllegalStateException ex) {

            mostrarError(ex.getMessage());
        }
    }

    private void actualizarEstado(String mensaje) {
        int n = equipo.getTamanoEquipo();
        String estado = mensaje + "  Integrantes: " + n + "/"
                + EquipoMaratonProgramacion.MAXIMO_INTEGRANTES;
        if (equipo.estaCompleto()) {
            estado += " (equipo completo)";
        } else if (equipo.cumpleMinimo()) {
            estado += " (cumple el mínimo)";
        } else {
            estado += " (faltan " + (EquipoMaratonProgramacion.MINIMO_INTEGRANTES - n)
                    + " para el mínimo)";
        }
        lblEstado.setText(estado);
    }

    private void habilitarIntegrantes(boolean habilitar) {
        txtNombre.setEnabled(habilitar);
        txtApellidos.setEnabled(habilitar);
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "No se pudo completar la acción",
                JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaEquipo().setVisible(true));
    }
}
