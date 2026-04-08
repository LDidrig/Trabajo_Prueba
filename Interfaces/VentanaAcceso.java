package Interfaces;

import Gestores.*;

import javax.swing.*;
import java.awt.*;

public class VentanaAcceso extends JFrame {

    public VentanaAcceso(GestorClientes gestorClientes,
                         GestorIngresoEgreso gestorIngresoEgreso,
                         GestionarEstacionamiento gestionarEstacionamiento) {

        setTitle("Panel de Acceso");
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

        JLabel titulo = new JLabel("Panel de Acceso", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(new Color(40, 60, 90));
        gbc.gridy = 0;
        panel.add(titulo, gbc);

        // Botones con mismo estilo que VentanaCuentas
        JButton btnIngreso = crearBoton("Registrar Ingreso");
        JButton btnEgreso = crearBoton("Registrar Egreso");
        JButton btnMovimientos = crearBoton("Ver Movimientos");

        btnIngreso.addActionListener(e -> new PanelIngreso(gestorIngresoEgreso, gestionarEstacionamiento));
        btnEgreso.addActionListener(e -> new PanelEgreso(gestorIngresoEgreso, gestorClientes));
        btnMovimientos.addActionListener(e -> new PanelMovimientos(gestorIngresoEgreso, gestorClientes));

        gbc.gridy = 1; panel.add(btnIngreso, gbc);
        gbc.gridy = 2; panel.add(btnEgreso, gbc);
        gbc.gridy = 3; panel.add(btnMovimientos, gbc);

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
