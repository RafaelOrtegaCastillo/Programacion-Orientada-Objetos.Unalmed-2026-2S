package ejercicio8_4;

import javax.swing.*;
import java.awt.*;

public class DialogoAgregarEmpleado extends JDialog {

    private final JTextField txtNombre = new JTextField(18);
    private final JTextField txtApellidos = new JTextField(18);
    private final JList<Cargo> listaCargo = new JList<>(Cargo.values());
    private final JCheckBox chkFemenino = new JCheckBox("Femenino");
    private final JSpinner spnDias = new JSpinner(new SpinnerNumberModel(30, 1, 31, 1));
    private final JTextField txtSalarioDia = new JTextField("0", 12);
    private final JTextField txtOtros = new JTextField("0", 12);
    private final JTextField txtSalud = new JTextField("0", 12);
    private final JTextField txtPensiones = new JTextField("0", 12);

    private Empleado empleadoCreado;

    public DialogoAgregarEmpleado(JFrame owner) {
        super(owner, "Agregar empleado", true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        listaCargo.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listaCargo.setSelectedIndex(0);
        listaCargo.setVisibleRowCount(3);

        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.anchor = GridBagConstraints.WEST;

        agregarFila(formulario, c, 0, "Nombre:", txtNombre);
        agregarFila(formulario, c, 1, "Apellidos:", txtApellidos);
        agregarFila(formulario, c, 2, "Cargo:", new JScrollPane(listaCargo));
        agregarFila(formulario, c, 3, "Género:", chkFemenino);
        agregarFila(formulario, c, 4, "Días trabajados (1-31):", spnDias);
        agregarFila(formulario, c, 5, "Salario por día:", txtSalarioDia);
        agregarFila(formulario, c, 6, "Otros ingresos:", txtOtros);
        agregarFila(formulario, c, 7, "Pagos por salud:", txtSalud);
        agregarFila(formulario, c, 8, "Aporte pensiones:", txtPensiones);

        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");
        btnGuardar.addActionListener(e -> guardar());
        btnCancelar.addActionListener(e -> dispose());
        JPanel botones = new JPanel(new GridLayout(1, 2, 8, 0));
        botones.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        botones.add(btnGuardar);
        botones.add(btnCancelar);

        setLayout(new BorderLayout());
        add(formulario, BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);
        getRootPane().setDefaultButton(btnGuardar);
        pack();
        setResizable(false);
        setLocationRelativeTo(owner);
    }

    private void guardar() {
        try {
            Cargo cargo = listaCargo.getSelectedValue();
            Genero genero = chkFemenino.isSelected() ? Genero.FEMENINO : Genero.MASCULINO;
            int dias = (Integer) spnDias.getValue();
            empleadoCreado = new Empleado(
                    txtNombre.getText(), txtApellidos.getText(), cargo, genero,
                    numero(txtSalarioDia, "El salario por día"), dias,
                    numero(txtOtros, "Los otros ingresos"),
                    numero(txtSalud, "El pago por salud"),
                    numero(txtPensiones, "El aporte a pensiones"));
            dispose();
        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Datos no válidos", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static double numero(JTextField campo, String nombre) {
        return Numeros.parsear(campo.getText(), nombre);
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

    public Empleado getEmpleadoCreado() {
        return empleadoCreado;
    }
}
