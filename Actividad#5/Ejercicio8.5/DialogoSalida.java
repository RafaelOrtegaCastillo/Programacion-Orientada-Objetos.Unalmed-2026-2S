package ejercicio8_5;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import java.awt.*;
import java.time.LocalDate;
import java.util.Date;

public class DialogoSalida extends JDialog {

    private final Hotel hotel;
    private final int numero;
    private final Habitacion habitacion;

    private final JSpinner spnFechaSalida;
    private final JLabel lblAviso = new JLabel(" ");
    private final JLabel lblDias = new JLabel("-");
    private final JLabel lblTotal = new JLabel("-");
    private final JButton btnCalcular = new JButton("Calcular total");
    private final JButton btnRegistrar = new JButton("Registrar salida");

    public DialogoSalida(JFrame owner, Hotel hotel, int numero) {
        super(owner, "Salida de huéspedes - Habitación " + numero, true);
        this.hotel = hotel;
        this.numero = numero;
        this.habitacion = hotel.buscar(numero);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        LocalDate hoy = LocalDate.now();
        LocalDate sugerida = hoy.isAfter(habitacion.getFechaIngreso()) ? hoy : habitacion.getFechaIngreso().plusDays(1);
        spnFechaSalida = new JSpinner(new SpinnerDateModel(Fechas.aDate(sugerida), null, null, java.util.Calendar.DAY_OF_MONTH));
        spnFechaSalida.setEditor(new JSpinner.DateEditor(spnFechaSalida, "dd/MM/yyyy"));
        spnFechaSalida.addChangeListener(this::fechaCambiada);

        JPanel datos = new JPanel(new GridLayout(4, 2, 8, 6));
        datos.setBorder(BorderFactory.createTitledBorder("Habitación a entregar"));
        datos.add(new JLabel("Habitación:"));
        datos.add(new JLabel(String.valueOf(numero)));
        datos.add(new JLabel("Huésped:"));
        datos.add(new JLabel(habitacion.getHuesped().getNombre() + " " + habitacion.getHuesped().getApellidos()));
        datos.add(new JLabel("Fecha de ingreso:"));
        datos.add(new JLabel(habitacion.getFechaIngreso().toString()));
        datos.add(new JLabel("Precio por día:"));
        datos.add(new JLabel(Hotel.formatearPesos(habitacion.getPrecioDia())));

        JPanel fila = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        fila.add(new JLabel("Fecha de salida:"));
        fila.add(spnFechaSalida);

        JPanel resultado = new JPanel(new GridLayout(2, 2, 8, 6));
        resultado.setBorder(BorderFactory.createTitledBorder("Cuenta"));
        resultado.add(new JLabel("Días de alojamiento:"));
        resultado.add(lblDias);
        resultado.add(new JLabel("Total a pagar:"));
        resultado.add(lblTotal);

        lblAviso.setForeground(new Color(170, 0, 0));

        btnCalcular.addActionListener(e -> calcular());
        btnRegistrar.addActionListener(e -> registrarSalida());
        btnRegistrar.setEnabled(false);
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> dispose());

        JPanel botones = new JPanel(new GridLayout(1, 3, 8, 0));
        botones.add(btnCalcular);
        botones.add(btnRegistrar);
        botones.add(btnCancelar);

        JPanel centro = new JPanel();
        centro.setLayout(new BoxLayout(centro, BoxLayout.Y_AXIS));
        centro.add(datos);
        centro.add(fila);
        centro.add(lblAviso);
        centro.add(resultado);

        JPanel raiz = new JPanel(new BorderLayout(8, 8));
        raiz.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        raiz.add(centro, BorderLayout.CENTER);
        raiz.add(botones, BorderLayout.SOUTH);
        setContentPane(raiz);

        validarFecha();
        pack();
        setResizable(false);
        setLocationRelativeTo(owner);
    }

    private void fechaCambiada(ChangeEvent e) {

        lblDias.setText("-");
        lblTotal.setText("-");
        btnRegistrar.setEnabled(false);
        validarFecha();
    }

    private void validarFecha() {
        try {
            hotel.calcularSalida(numero, fechaSeleccionada());
            lblAviso.setText(" ");
            btnCalcular.setEnabled(true);
        } catch (IllegalArgumentException | IllegalStateException ex) {
            lblAviso.setText(ex.getMessage());
            btnCalcular.setEnabled(false);
        }
    }

    private void calcular() {
        try {
            Factura f = hotel.calcularSalida(numero, fechaSeleccionada());
            lblDias.setText(f.getDias() + (f.getDias() == 1 ? " día" : " días"));
            lblTotal.setText(Hotel.formatearPesos(f.getTotal()));
            btnRegistrar.setEnabled(true);
        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Fecha no válida", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void registrarSalida() {
        int opcion = JOptionPane.showConfirmDialog(this,
                "¿Confirma la salida del huésped y el pago de " + lblTotal.getText() + "?\n"
                        + "La habitación " + numero + " quedará disponible.",
                "Confirmar salida", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (opcion == JOptionPane.YES_OPTION) {
            hotel.registrarSalida(numero);
            JOptionPane.showMessageDialog(this, "Salida registrada. La habitación " + numero + " está disponible.",
                    "Salida registrada", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        }
    }

    private LocalDate fechaSeleccionada() {
        return Fechas.aLocalDate((Date) spnFechaSalida.getValue());
    }
}
