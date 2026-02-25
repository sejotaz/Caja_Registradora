import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Caja_Registradora extends JFrame {

    // Denominaciones
    private int[] denominaciones = {20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50};
    private String[] tipo = {"Billete", "Billete", "Billete", "Billete", "Billete",
            "Moneda", "Moneda", "Moneda", "Moneda"};

    private int[] existencia = new int[denominaciones.length];

    private JTextField txtDevuelta;
    private JTable tabla;
    private DefaultTableModel modelo;

    public Caja_Registradora() {

        setTitle("Caja Registradora");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel superior
        JPanel panelSuperior = new JPanel(new GridLayout(2, 1));

        JButton btnExistencia = new JButton("Ingresar Existencia");
        JButton btnCalcular = new JButton("Calcular Devuelta");

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnExistencia);
        panelBotones.add(btnCalcular);

        JPanel panelDevuelta = new JPanel();
        panelDevuelta.add(new JLabel("Valor de la Devuelta: "));
        txtDevuelta = new JTextField(10);
        panelDevuelta.add(txtDevuelta);

        panelSuperior.add(panelDevuelta);
        panelSuperior.add(panelBotones);

        add(panelSuperior, BorderLayout.NORTH);

        // Tabla
        modelo = new DefaultTableModel();
        modelo.addColumn("Denominación");
        modelo.addColumn("Tipo");
        modelo.addColumn("Cantidad a Usar");

        tabla = new JTable(modelo);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // Eventos
        btnExistencia.addActionListener(e -> ingresarExistencia());
        btnCalcular.addActionListener(e -> calcularDevuelta());
    }

    private void ingresarExistencia() {

        for (int i = 0; i < denominaciones.length; i++) {
            String input = JOptionPane.showInputDialog(
                    "Ingrese existencia de $" + denominaciones[i]);

            if (input != null) {
                existencia[i] = Integer.parseInt(input);
            }
        }

        JOptionPane.showMessageDialog(this, "Existencia registrada correctamente.");
    }

    private void calcularDevuelta() {

        modelo.setRowCount(0);

        int valorDevuelta;

        try {
            valorDevuelta = Integer.parseInt(txtDevuelta.getText());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Ingrese un valor válido.");
            return;
        }

        int restante = valorDevuelta;

        for (int i = 0; i < denominaciones.length; i++) {

            int cantidadNecesaria = restante / denominaciones[i];

            if (cantidadNecesaria > 0) {

                int usar = Math.min(cantidadNecesaria, existencia[i]);

                if (usar > 0) {
                    modelo.addRow(new Object[]{
                            "$" + denominaciones[i],
                            tipo[i],
                            usar
                    });

                    restante -= usar * denominaciones[i];
                }
            }
        }

        if (restante > 0) {
            JOptionPane.showMessageDialog(this,
                    "No hay suficiente dinero para completar la devuelta.");
        }
    }

    public static void main(String[] args) {
        new Caja_Registradora().setVisible(true);
    }
}