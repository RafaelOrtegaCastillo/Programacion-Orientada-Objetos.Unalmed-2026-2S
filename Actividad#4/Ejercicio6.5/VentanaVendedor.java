package ejercicio6_5;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class VentanaVendedor extends JFrame {

    private final JTextField txtNombre = new JTextField(18);
    private final JTextField txtApellidos = new JTextField(18);
    private final JTextField txtEdad = new JTextField(6);

    private final List<Vendedor> vendedores = new ArrayList<>();
    private final DefaultTableModel modeloTabla = new DefaultTableModel(
            new Object[]{"Nombre", "Apellidos", "Edad"}, 0) {
        @Override
        public boolean isCellEditable(int fila, int columna) {
            return false;
        }
    };
    private final JTextArea detalle = new JTextArea(5, 40);
    private final JLabel lblEstado = new JLabel("Ingrese los datos del vendedor.");

    public VentanaVendedor() {
        super("Ejercicio 6.5 - Clase Vendedor");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        JPanel raiz = new JPanel(new BorderLayout(10, 10));
        raiz.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        raiz.add(crearFormulario(), BorderLayout.NORTH);
        raiz.add(crearTablaYDetalle(), BorderLayout.CENTER);
        raiz.add(lblEstado, BorderLayout.SOUTH);
        setContentPane(raiz);

        pack();
        setLocationRelativeTo(null);
    }

    private JPanel crearFormulario() {
        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBorder(BorderFactory.createTitledBorder("Datos del vendedor"));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 6, 4, 6);
        c.anchor = GridBagConstraints.WEST;

        agregarCampo(formulario, c, 0, "Nombre:", txtNombre);
        agregarCampo(formulario, c, 1, "Apellidos:", txtApellidos);
        agregarCampo(formulario, c, 2, "Edad:", txtEdad);

        JButton btnRegistrar = new JButton("Verificar y registrar");
        btnRegistrar.addActionListener(e -> registrarVendedor());
        txtEdad.addActionListener(e -> registrarVendedor());

        c.gridx = 0;
        c.gridy = 3;
        c.gridwidth = 2;
        c.anchor = GridBagConstraints.CENTER;
        formulario.add(btnRegistrar, c);
        return formulario;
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

    private JComponent crearTablaYDetalle() {
        JTable tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getSelectionModel().addListSelectionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (!e.getValueIsAdjusting() && fila >= 0) {
                detalle.setText(vendedores.get(fila).toString());
            }
        });

        detalle.setEditable(false);
        detalle.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));

        JPanel panel = new JPanel(new BorderLayout(6, 6));
        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel panelDetalle = new JPanel(new BorderLayout());
        panelDetalle.setBorder(BorderFactory.createTitledBorder("Detalle del vendedor seleccionado"));
        panelDetalle.add(new JScrollPane(detalle), BorderLayout.CENTER);
        panel.add(panelDetalle, BorderLayout.SOUTH);
        return panel;
    }

    private void registrarVendedor() {
        try {
            String nombre = txtNombre.getText().trim();
            String apellidos = txtApellidos.getText().trim();
            int edad = leerEdad(txtEdad.getText().trim());

            Vendedor vendedor = new Vendedor(nombre, apellidos, edad);
            vendedores.add(vendedor);
            modeloTabla.addRow(new Object[]{vendedor.getNombre(), vendedor.getApellidos(), vendedor.getEdad()});

            limpiarFormulario();
            lblEstado.setText("Vendedor registrado correctamente. Total: " + vendedores.size());
        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Datos no válidos", JOptionPane.ERROR_MESSAGE);
            lblEstado.setText("Registro rechazado: " + ex.getMessage());
        }
    }

    private int leerEdad(String texto) {
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("La edad debe ser un número entero");
        }
    }

    private void limpiarFormulario() {
        txtNombre.setText("");
        txtApellidos.setText("");
        txtEdad.setText("");
        txtNombre.requestFocusInWindow();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaVendedor().setVisible(true));
    }
}
