package ejercicio8_4;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DialogoNomina extends JDialog {

    public DialogoNomina(JFrame owner, Nomina nomina) {
        super(owner, "Cálculo de la nómina", false);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        DefaultTableModel modelo = new DefaultTableModel(
                new Object[]{"Nombre", "Apellidos", "Sueldo mensual"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        for (Empleado e : nomina.getEmpleados()) {
            modelo.addRow(new Object[]{
                    e.getNombre(), e.getApellidos(), Nomina.formatear(e.calcularSalarioMensual())});
        }
        JTable tabla = new JTable(modelo);
        tabla.setRowHeight(22);

        JLabel total = new JLabel("Total de la nómina: $ " + Nomina.formatear(nomina.calcularTotal()));
        total.setFont(total.getFont().deriveFont(Font.BOLD, 15f));
        total.setHorizontalAlignment(SwingConstants.RIGHT);

        JPanel sur = new JPanel(new BorderLayout());
        sur.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        sur.add(total, BorderLayout.CENTER);

        JPanel raiz = new JPanel(new BorderLayout(8, 8));
        raiz.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        raiz.add(new JScrollPane(tabla), BorderLayout.CENTER);
        raiz.add(sur, BorderLayout.SOUTH);
        setContentPane(raiz);

        setSize(560, 340);
        setLocationRelativeTo(owner);
    }
}
