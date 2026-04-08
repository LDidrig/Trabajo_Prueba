package Interfaces;

import Gestores.*;
import Modelos.*;
import java.awt.*;
import javax.swing.*;

public class PanelCrearCuentas extends JFrame {

    public PanelCrearCuentas(GestorClientes gestor) {
        setTitle("Crear Cliente");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 245));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 15, 10, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Crear Cliente");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setForeground(new Color(50, 50, 50));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titulo, gbc);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        panel.add(lblNombre, gbc);

        JTextField txtNombre = new JTextField();
        txtNombre.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtNombre.setPreferredSize(new Dimension(200, 25));
        gbc.gridx = 1;
        panel.add(txtNombre, gbc);

        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(lblApellido, gbc);

        JTextField txtApellido = new JTextField();
        txtApellido.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtApellido.setPreferredSize(new Dimension(150, 25));
        gbc.gridx = 1;
        panel.add(txtApellido, gbc);

        JLabel lblLegajo = new JLabel("Legajo:");
        lblLegajo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(lblLegajo, gbc);

        JTextField txtLegajo = new JTextField();
        txtLegajo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtLegajo.setPreferredSize(new Dimension(150, 25));
        gbc.gridx = 1;
        panel.add(txtLegajo, gbc);

        JLabel lblTipo = new JLabel("Tipo Cliente:");
        lblTipo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(lblTipo, gbc);

        JComboBox<TipoCliente> comboTipo = new JComboBox<>();
        comboTipo.addItem(new TipoCliente("Estudiante", 0.5));
        comboTipo.addItem(new TipoCliente("Docente",  0.8));
        comboTipo.addItem(new TipoCliente("No Docente",  0.9));
        comboTipo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 1;
        panel.add(comboTipo, gbc);

        JButton btnCrear = new JButton("Crear Cliente");
        btnCrear.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnCrear.setBackground(new Color(70, 130, 180));
        btnCrear.setForeground(Color.WHITE);
        btnCrear.setFocusPainted(false);
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        panel.add(btnCrear, gbc);

        btnCrear.addActionListener(e -> {
            String nombre = txtNombre.getText();
            String apellido = txtApellido.getText();
            int legajo;
            try {
                legajo = Integer.parseInt(txtLegajo.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Legajo inválido. Ingrese un número.",
                        "Error",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            TipoCliente tipo = (TipoCliente) comboTipo.getSelectedItem();

            boolean condicion = gestor.crearCliente(nombre, apellido, legajo, tipo);

            String resultado = "";

            if (condicion == true) {
                resultado = "Cliente registrado exitosamente:\n\n" +
                        "Nombre: " + nombre + "\n" +
                        "Apellido: " + apellido + "\n" +
                        "Legajo: " + legajo + "\n" +
                        "Tipo: " + tipo + "\n" +
                        "Descuento: " + (100 - tipo.getDescuento() * 100) + "%";
            } else {
                resultado = "Ya existe un cliente con el legajo " + legajo;
            }
            JOptionPane.showMessageDialog(this,
                    resultado,
                    resultado.startsWith("Cliente registrado") ? "Registro exitoso" : "Error",
                    resultado.startsWith("Cliente registrado") ? JOptionPane.INFORMATION_MESSAGE
                            : JOptionPane.WARNING_MESSAGE);
        });

        add(panel);
        setVisible(true);
    }
}
