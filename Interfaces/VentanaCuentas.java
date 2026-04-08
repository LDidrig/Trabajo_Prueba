package Interfaces;

import Gestores.GestorClientes;
import javax.swing.*;
import java.awt.*;

public class VentanaCuentas extends JFrame {

    public VentanaCuentas(GestorClientes gestorClientes) {
        setTitle("Gestión de Clientes");
        setSize(420, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(new Color(245, 248, 250));

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(250, 252, 255));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 10, 12, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridwidth = 1;

        JLabel titulo = new JLabel("Gestión de Clientes", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(new Color(40, 60, 90));
        gbc.gridy = 0;
        panel.add(titulo, gbc);

        JButton btnCrear = crearBoton("Crear Cliente");
        JButton btnRecargar = crearBoton("Recargar Cuenta");
        JButton btnVehiculo = crearBoton("Registrar Vehículo");
        JButton btnClientes = crearBoton("Consultar Cliente");
        JButton btnVehiculos = crearBoton("Consultar Vehículo");

        btnCrear.addActionListener(e -> new PanelCrearCuentas(gestorClientes));
        btnRecargar.addActionListener(e -> new PanelRecargarCuenta(gestorClientes));
        btnVehiculo.addActionListener(e -> new PanelRegistrarVehiculo(gestorClientes));
        btnClientes.addActionListener(e -> new PanelConsultarCliente(gestorClientes));
        btnVehiculos.addActionListener(e -> new PanelConsultarVehiculo(gestorClientes));

        gbc.gridy = 1;
        panel.add(btnCrear, gbc);
        gbc.gridy = 2;
        panel.add(btnRecargar, gbc);
        gbc.gridy = 3;
        panel.add(btnVehiculo, gbc);
        gbc.gridy = 4;
        panel.add(btnClientes, gbc);
        gbc.gridy = 5;
        panel.add(btnVehiculos, gbc);

        add(panel);
        setVisible(true);

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                gestorClientes.exportarClientesAlCerrar();
                gestorClientes.exportarVehiculosAlCerrar();
            }
        });
    }

    private JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        boton.setBackground(new Color(70, 130, 180));
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(50, 100, 160)),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        return boton;
    }
}