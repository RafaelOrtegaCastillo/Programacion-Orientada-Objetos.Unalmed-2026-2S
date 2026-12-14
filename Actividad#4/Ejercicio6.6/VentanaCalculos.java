package ejercicio6_6;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.function.Function;

public class VentanaCalculos extends JFrame {

    public VentanaCalculos() {
        super("Ejercicio 6.6 - Cálculos numéricos y excepciones aritméticas");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Logaritmo y raíz", crearPanelPrincipal());
        pestanas.addTab("Ejercicios propuestos", crearPanelPropuestos());

        setContentPane(pestanas);
        setSize(680, 480);
        setLocationRelativeTo(null);
    }

    private JPanel crearPanelPrincipal() {
        JTextField txtValor = new JTextField(12);
        JTextArea salida = new JTextArea();
        salida.setEditable(false);
        salida.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));

        JButton btnLog = new JButton("Logaritmo neperiano");
        JButton btnRaiz = new JButton("Raíz cuadrada");
        JButton btnAmbos = new JButton("Calcular ambos");

        btnLog.addActionListener(e ->
                ejecutar(salida, txtValor, "ln", CalculosNumericos::logaritmoNeperiano));
        btnRaiz.addActionListener(e ->
                ejecutar(salida, txtValor, "√", CalculosNumericos::raizCuadrada));
        btnAmbos.addActionListener(e -> {
            ejecutar(salida, txtValor, "ln", CalculosNumericos::logaritmoNeperiano);
            ejecutar(salida, txtValor, "√", CalculosNumericos::raizCuadrada);
        });

        JPanel entrada = new JPanel(new FlowLayout(FlowLayout.LEFT));
        entrada.add(new JLabel("Valor numérico:"));
        entrada.add(txtValor);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        botones.add(btnLog);
        botones.add(btnRaiz);
        botones.add(btnAmbos);

        JPanel norte = new JPanel(new BorderLayout());
        norte.add(entrada, BorderLayout.NORTH);
        norte.add(botones, BorderLayout.SOUTH);

        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(norte, BorderLayout.NORTH);
        panel.add(new JScrollPane(salida), BorderLayout.CENTER);
        return panel;
    }

    private void ejecutar(JTextArea salida, JTextField txtValor, String nombre,
                          java.util.function.DoubleUnaryOperator operacion) {
        try {
            double valor = numero(txtValor.getText().trim(), "El valor");
            double resultado = operacion.applyAsDouble(valor);
            salida.append(String.format("%s(%s) = %.6f%n", nombre, valor, resultado));
        } catch (IllegalArgumentException | ArithmeticException ex) {
            salida.append(nombre + ": " + ex.getMessage() + "\n");
        }
    }

    private JPanel crearPanelPropuestos() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(crearSeccion("Pendiente de una recta (x1, y1) - (x2, y2)",
                new String[]{"x1", "y1", "x2", "y2"},
                t -> "m = " + fmt(CalculosNumericos.pendiente(
                        numero(t[0], "x1"), numero(t[1], "y1"),
                        numero(t[2], "x2"), numero(t[3], "y2")))));

        panel.add(crearSeccion("Punto medio de una recta (x1, y1) - (x2, y2)",
                new String[]{"x1", "y1", "x2", "y2"},
                t -> {
                    double[] p = CalculosNumericos.puntoMedio(
                            numero(t[0], "x1"), numero(t[1], "y1"),
                            numero(t[2], "x2"), numero(t[3], "y2"));
                    return "Punto medio = (" + fmt(p[0]) + ", " + fmt(p[1]) + ")";
                }));

        panel.add(crearSeccion("Raíces de la ecuación ax² + bx + c = 0",
                new String[]{"a", "b", "c"},
                t -> {
                    double[] r = CalculosNumericos.raicesCuadraticas(
                            numero(t[0], "a"), numero(t[1], "b"), numero(t[2], "c"));
                    if (r.length == 0) {
                        return "No tiene raíces reales";
                    }
                    return "x1 = " + fmt(r[0]) + ", x2 = " + fmt(r[1]);
                }));

        panel.add(crearSeccion("Conversión de base 10 a base b",
                new String[]{"Número (base 10)", "Base b (2-36)"},
                t -> CalculosNumericos.convertirABase(
                        entero(t[0], "El número"), entero(t[1], "La base")) ));

        return panel;
    }

    private JPanel crearSeccion(String titulo, String[] etiquetas,
                                Function<String[], String> accion) {
        JTextField[] campos = new JTextField[etiquetas.length];

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder(titulo));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(3, 6, 3, 6);
        c.anchor = GridBagConstraints.WEST;

        for (int i = 0; i < etiquetas.length; i++) {
            c.gridx = i * 2;
            c.gridy = 0;
            panel.add(new JLabel(etiquetas[i] + ":"), c);
            campos[i] = new JTextField(8);
            c.gridx = i * 2 + 1;
            panel.add(campos[i], c);
        }

        JLabel resultado = new JLabel(" ");
        resultado.setFont(resultado.getFont().deriveFont(Font.BOLD));
        JButton boton = new JButton("Calcular");
        boton.addActionListener(e -> {
            String[] textos = Arrays.stream(campos)
                    .map(campo -> campo.getText().trim())
                    .toArray(String[]::new);
            try {
                resultado.setText(accion.apply(textos));
            } catch (IllegalArgumentException | ArithmeticException ex) {
                resultado.setText("Error: " + ex.getMessage());
            }
        });

        c.gridx = 0;
        c.gridy = 1;
        c.gridwidth = etiquetas.length * 2;
        panel.add(boton, c);
        c.gridy = 2;
        panel.add(resultado, c);
        return panel;
    }

    private static double numero(String texto, String campo) {
        try {
            return Double.parseDouble(texto);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(campo + " debe ser numérico");
        }
    }

    private static long entero(String texto, String campo) {
        try {
            return Long.parseLong(texto);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(campo + " debe ser un entero");
        }
    }

    private static String fmt(double valor) {
        return String.format("%.4f", valor);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaCalculos().setVisible(true));
    }
}
