package ejercicio8_4;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class VentanaNomina extends JFrame {

    private final Nomina nomina = new Nomina();
    private final JLabel lblResumen = new JLabel("", SwingConstants.CENTER);

    public VentanaNomina() {
        super("Nómina de la empresa");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setJMenuBar(crearBarraMenu());

        JLabel instrucciones = new JLabel(
                "<html><center>Use el menú <b>Nómina</b> para agregar empleados,<br>"
                        + "calcular la nómina o guardarla en un archivo.</center></html>",
                SwingConstants.CENTER);
        instrucciones.setFont(instrucciones.getFont().deriveFont(14f));

        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        centro.add(instrucciones, BorderLayout.CENTER);
        centro.add(lblResumen, BorderLayout.SOUTH);

        setContentPane(centro);
        actualizarResumen();
        setSize(560, 300);
        setLocationRelativeTo(null);
    }

    private JMenuBar crearBarraMenu() {
        JMenu menu = new JMenu("Nómina");
        menu.setMnemonic('N');

        JMenuItem agregar = new JMenuItem("Agregar empleado");
        agregar.addActionListener(e -> agregarEmpleado());

        JMenuItem calcular = new JMenuItem("Calcular nómina");
        calcular.addActionListener(e -> calcularNomina());

        JMenuItem guardar = new JMenuItem("Guardar archivo");
        guardar.addActionListener(e -> guardarArchivo());

        JMenuItem salir = new JMenuItem("Salir");
        salir.addActionListener(e -> dispose());

        menu.add(agregar);
        menu.add(calcular);
        menu.addSeparator();
        menu.add(guardar);
        menu.addSeparator();
        menu.add(salir);

        JMenuBar barra = new JMenuBar();
        barra.add(menu);
        return barra;
    }

    private void agregarEmpleado() {
        DialogoAgregarEmpleado dialogo = new DialogoAgregarEmpleado(this);
        dialogo.setVisible(true);
        Empleado nuevo = dialogo.getEmpleadoCreado();
        if (nuevo != null) {
            nomina.agregar(nuevo);
            actualizarResumen();
            JOptionPane.showMessageDialog(this,
                    "Empleado " + nuevo.getNombre() + " " + nuevo.getApellidos() + " agregado.",
                    "Empleado agregado", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void calcularNomina() {
        if (nomina.estaVacia()) {
            mostrarAviso("No hay empleados registrados.");
            return;
        }
        new DialogoNomina(this, nomina).setVisible(true);
    }

    private void guardarArchivo() {
        if (nomina.estaVacia()) {
            mostrarAviso("No hay empleados registrados para guardar.");
            return;
        }
        JFileChooser selector = new JFileChooser();
        selector.setDialogTitle("Seleccione la carpeta donde se guardará Nómina.txt");
        selector.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        if (selector.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File carpeta = selector.getSelectedFile();
            try {
                File archivo = nomina.guardar(carpeta);
                JOptionPane.showMessageDialog(this,
                        "Archivo guardado en:\n" + archivo.getAbsolutePath(),
                        "Archivo guardado", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "No se pudo guardar el archivo.\n" + ex.getMessage(),
                        "Error al guardar", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void actualizarResumen() {
        lblResumen.setText("Empleados registrados: " + nomina.getEmpleados().size());
    }

    private void mostrarAviso(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Aviso", JOptionPane.WARNING_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaNomina().setVisible(true));
    }
}
