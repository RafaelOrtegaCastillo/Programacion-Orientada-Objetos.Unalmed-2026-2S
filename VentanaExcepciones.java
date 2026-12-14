package ejercicio6_4;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

public class VentanaExcepciones extends JFrame {

    public VentanaExcepciones() {
        super("Ejercicio 6.4 - Bloques try / catch / finally");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Método main (p. 400)",
                crearPanel("Ejecutar main", PruebaExcepciones::ejecutarMain));
        pestanas.addTab("Índice fuera de límite",
                crearPanel("Ejecutar ejemplo", PruebaExcepciones::ejecutarIndiceFueraDeLimite));
        pestanas.addTab("Formato de número",
                crearPanel("Ejecutar ejemplo", PruebaExcepciones::ejecutarFormatoNumero));

        setContentPane(pestanas);
        setSize(620, 460);
        setLocationRelativeTo(null);
    }

    private JPanel crearPanel(String textoBoton, Consumer<Consumer<String>> ejemplo) {
        JTextArea salida = new JTextArea();
        salida.setEditable(false);
        salida.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));

        JButton boton = new JButton(textoBoton);
        boton.addActionListener(e -> {
            salida.setText("");
            ejemplo.accept(linea -> salida.append(linea + "\n"));
        });

        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(new JLabel("Pulse el botón para ver la traza de ejecución:"), BorderLayout.NORTH);
        panel.add(new JScrollPane(salida), BorderLayout.CENTER);
        panel.add(boton, BorderLayout.SOUTH);
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaExcepciones().setVisible(true));
    }
}
