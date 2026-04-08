package Interfaces;

import Gestores.*;
import java.awt.*;
import javax.swing.*;

public class VentanaGerente extends JFrame {

    public VentanaGerente(GestorClientes gestorClientes,
                          GestorIngresoEgreso gestorIngresoEgreso,
                          GestionarEstacionamiento gestionarEstacionamiento) {

        setTitle("Panel del Gerente");
        setSize(420, 520);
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

        JLabel titulo = new JLabel("Panel del Gerente", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(new Color(40, 60, 90));
        gbc.gridy = 0;
        panel.add(titulo, gbc);

        JButton btnMovimientos = crearBoton("Ver Movimientos");
        JButton btnClientes = crearBoton("Consultar Clientes");
        JButton btnVehiculos = crearBoton("Consultar Vehículos");
        JButton btnEmpleados = crearBoton("Gestión de Empleados");

        btnMovimientos.addActionListener(e -> new PanelMovimientos(gestorIngresoEgreso, gestorClientes));
        btnClientes.addActionListener(e -> new PanelConsultarCliente(gestorClientes));
        btnVehiculos.addActionListener(e -> new PanelConsultarVehiculo(gestorClientes));
        btnEmpleados.addActionListener(e -> new PanelGestionEmpleados("usuarios.txt"));

        gbc.gridy = 1; panel.add(btnMovimientos, gbc);
        gbc.gridy = 2; panel.add(btnClientes, gbc);
        gbc.gridy = 3; panel.add(btnVehiculos, gbc);
        gbc.gridy = 4; panel.add(btnEmpleados, gbc);

        add(panel);
        setVisible(true);

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                gestorClientes.exportarClientesAlCerrar();
                gestorClientes.exportarVehiculosAlCerrar();
                gestorIngresoEgreso.exportarMovimientosAlCerrar();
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
