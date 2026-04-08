package Interfaces;

import Gestores.GestorClientes;
import Modelos.Cliente;
import javax.swing.*;
import java.awt.*;

public class PanelRecargarCuenta extends JFrame {

    public PanelRecargarCuenta(GestorClientes gestorClientes) {
        setTitle("Recargar Cuenta");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 245));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 15, 10, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Recargar Cuenta");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titulo, gbc);

        JLabel lblLegajo = new JLabel("Legajo del cliente:");
        lblLegajo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        panel.add(lblLegajo, gbc);

        JTextField txtLegajo = new JTextField();
        txtLegajo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtLegajo.setPreferredSize(new Dimension(150, 25));

        gbc.gridx = 1;
        panel.add(txtLegajo, gbc);

        JLabel lblMonto = new JLabel("Monto a recargar:");
        lblMonto.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(lblMonto, gbc);

        JTextField txtMonto = new JTextField();
        txtMonto.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 1;
        panel.add(txtMonto, gbc);

        JButton btnRecargar = new JButton("Recargar");
        btnRecargar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnRecargar.setBackground(new Color(70, 130, 180));
        btnRecargar.setForeground(Color.WHITE);
        btnRecargar.setFocusPainted(false);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        panel.add(btnRecargar, gbc);

        btnRecargar.addActionListener(e -> {
            int legajo;
            double monto;
            try {
                legajo = Integer.parseInt(txtLegajo.getText().trim());
                monto = Double.parseDouble(txtMonto.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Legajo y monto deben ser numéricos.",
                        "Error de entrada",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            Cliente cliente = gestorClientes.buscarPorLegajo(legajo);
            if (cliente == null) {
                JOptionPane.showMessageDialog(this,
                        "No se encontró un cliente con el legajo " + legajo,
                        "Cliente inexistente",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            gestorClientes.recargarCuenta(legajo, monto);

            String mensaje = "Recarga exitosa:\n\n" +
                    "Cliente: " + cliente.getNombre() + " " + cliente.getApellido() + "\n" +
                    "Legajo: " + cliente.getLegajo() + "\n" +
                    "Monto recargado: $" + monto + "\n" +
                    "Nuevo saldo: $" + cliente.getCuenta().getSaldo();

            JOptionPane.showMessageDialog(this,
                    mensaje,
                    "Recarga confirmada",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        add(panel);
        setVisible(true);
    }
}
