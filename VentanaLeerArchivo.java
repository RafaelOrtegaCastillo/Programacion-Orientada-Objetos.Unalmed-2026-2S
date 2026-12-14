package ejercicio6_8;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class VentanaLeerArchivo extends JFrame {

    private final JTextField txtRuta = new JTextField(35);
    private final JCheckBox chkMayusculas = new JCheckBox("Convertir a mayúsculas");
    private final JTextArea contenido = new JTextArea();
    private final JLabel lblEstado = new JLabel(" ");

    public VentanaLeerArchivo() {
        super("Ejercicio 6.8 - Lectura de archivos de texto");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        contenido.setEditable(false);
        contenido.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        txtRuta.setText(new File("prueba.txt").getAbsolutePath());
        txtRuta.addActionListener(e -> leerArchivo());

        JPanel raiz = new JPanel(new BorderLayout(8, 8));
        raiz.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        raiz.add(crearPanelSuperior(), BorderLayout.NORTH);
        raiz.add(new JScrollPane(contenido), BorderLayout.CENTER);
        raiz.add(lblEstado, BorderLayout.SOUTH);
        setContentPane(raiz);

        setSize(720, 480);
        setLocationRelativeTo(null);
    }

    private JPanel crearPanelSuperior() {
        JButton btnExaminar = new JButton("Examinar...");
        btnExaminar.addActionListener(e -> seleccionarArchivo());

        JButton btnLeer = new JButton("Leer archivo");
        btnLeer.addActionListener(e -> leerArchivo());

        JPanel ruta = new JPanel(new BorderLayout(6, 0));
        ruta.add(new JLabel("Ruta del archivo:"), BorderLayout.WEST);
        ruta.add(txtRuta, BorderLayout.CENTER);
        ruta.add(btnExaminar, BorderLayout.EAST);

        JPanel opciones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        opciones.add(chkMayusculas);
        opciones.add(btnLeer);

        JPanel panel = new JPanel(new BorderLayout(4, 6));
        panel.add(ruta, BorderLayout.NORTH);
        panel.add(opciones, BorderLayout.SOUTH);
        return panel;
    }

    private void seleccionarArchivo() {
        JFileChooser selector = new JFileChooser();
        selector.setFileFilter(new FileNameExtensionFilter("Archivos de texto (*.txt)", "txt"));
        if (selector.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            txtRuta.setText(selector.getSelectedFile().getAbsolutePath());
            leerArchivo();
        }
    }

    private void leerArchivo() {
        String ruta = txtRuta.getText().trim();
        try {
            List<String> lineas = LeerArchivo.leerLineas(ruta, chkMayusculas.isSelected());
            contenido.setText(String.join("\n", lineas));
            contenido.setCaretPosition(0);
            lblEstado.setText("Archivo leído: " + lineas.size() + " línea(s).");
        } catch (IOException ex) {
            contenido.setText("");
            lblEstado.setText("No se pudo leer el archivo.");
            JOptionPane.showMessageDialog(this,
                    "No se pudo leer el archivo.\n" + ex.getMessage(),
                    "Error de lectura", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaLeerArchivo().setVisible(true));
    }
}
