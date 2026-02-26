package sistema;

import javax.swing.*;
import java.awt.*;

public class FrmDevuelta extends JFrame {

    private Cajero cajero = new Cajero();
    private int[] existencias = new int[7];

    private JTextArea txtSalida;
    private JTextField txtValor;

    public FrmDevuelta() {

        setTitle("Sistema de Devuelta");
        setSize(600, 500);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel lblValor = new JLabel("Valor a devolver:");
        lblValor.setBounds(30, 20, 150, 25);
        add(lblValor);

        txtValor = new JTextField();
        txtValor.setBounds(150, 20, 150, 25);
        add(txtValor);

        JButton btnExistencias = new JButton("Ingresar Existencias");
        btnExistencias.setBounds(30, 60, 200, 30);
        add(btnExistencias);

        JButton btnCalcular = new JButton("Calcular Devuelta");
        btnCalcular.setBounds(250, 60, 200, 30);
        add(btnCalcular);

        txtSalida = new JTextArea();
        txtSalida.setBounds(30, 110, 520, 320);
        txtSalida.setFont(new Font("Monospaced", Font.PLAIN, 14));
        add(txtSalida);

        btnExistencias.addActionListener(e -> ingresarExistencias());
        btnCalcular.addActionListener(e -> calcular());
    }

    private void ingresarExistencias() {

        try {
            int[] denominaciones = cajero.getDenominaciones();
            String[] tipo = cajero.getTipo();

            for (int i = 0; i < denominaciones.length; i++) {
                String dato = JOptionPane.showInputDialog(
                        "Ingrese existencia de " + tipo[i] +
                        " $" + denominaciones[i]);

                existencias[i] = Integer.parseInt(dato);
            }

            cajero.setExistencias(existencias);
            JOptionPane.showMessageDialog(this, "Existencias registradas");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Ingrese solo números");
        }
    }

    private void calcular() {

        try {
            int valor = Integer.parseInt(txtValor.getText());

            int[] resultado = cajero.calcularDevuelta(valor);
            mostrarTabla(resultado);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Ingrese un valor válido");
        }
    }

    private void mostrarTabla(int[] resultado) {

        txtSalida.setText("");

        int[] denominaciones = cajero.getDenominaciones();
        String[] tipo = cajero.getTipo();

        txtSalida.append("DENOMINACION\tTIPO\tCANTIDAD\n");
        txtSalida.append("--------------------------------------------------\n");

        for (int i = 0; i < resultado.length; i++) {
            if (resultado[i] > 0) {
                txtSalida.append("$" + denominaciones[i] + "\t\t" +
                        tipo[i] + "\t" +
                        resultado[i] + "\n");
            }
        }
    }
}
