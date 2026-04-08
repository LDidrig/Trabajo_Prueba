package Interfaces;

import Gestores.*;
import Modelos.IngresoEgreso;
import Modelos.Plaza;
import javax.swing.*;
import java.awt.*;

public class PanelIngreso extends JFrame {
    private final GestionarEstacionamiento gestionarEstacionamiento;
    private final JComboBox<Plaza> comboPlazas;

    public PanelIngreso(GestorIngresoEgreso gestor, GestionarEstacionamiento gestionarEstacionamiento) {
        this.gestionarEstacionamiento = gestionarEstacionamiento;

        setTitle("Registrar Ingreso");
        setSize(450, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 245));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // margen entre componentes
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Registrar Ingreso");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setForeground(new Color(50, 50, 50));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titulo, gbc);

        JLabel lblPatente = new JLabel("Patente:");
        lblPatente.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        panel.add(lblPatente, gbc);

        JTextField txtPatente = new JTextField(15);
        txtPatente.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 1;
        panel.add(txtPatente, gbc);

        JLabel lblPlaza = new JLabel("Plaza:");
        lblPlaza.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(lblPlaza, gbc);

        comboPlazas = new JComboBox<>();
        comboPlazas.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        cargarPlazas();
        gbc.gridx = 1;
        panel.add(comboPlazas, gbc);

        JButton btnRegistrar = new JButton("Registrar");
        btnRegistrar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnRegistrar.setBackground(new Color(70, 130, 180));
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setFocusPainted(false);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        panel.add(btnRegistrar, gbc);

        btnRegistrar.addActionListener(e -> {
            Plaza plaza = (Plaza) comboPlazas.getSelectedItem();
            String patente = txtPatente.getText().trim();

            if (plaza == null || patente.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Debe ingresar una patente y seleccionar una plaza.",
                        "Datos incompletos",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (plaza.getEstado().equalsIgnoreCase("Ocupada")) {
                JOptionPane.showMessageDialog(this,
                        "La plaza seleccionada ya está ocupada.",
                        "Plaza ocupada",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            IngresoEgreso ingresoActivo = gestor.buscarIngresoActivoPorPatente(patente);
            if (ingresoActivo != null) {
                JOptionPane.showMessageDialog(this,
                        "Ya existe un ingreso activo para la patente: " + patente,
                        "Ingreso duplicado",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            gestor.registrarIngreso(plaza, patente);

            JOptionPane.showMessageDialog(this,
                    "Ingreso registrado correctamente en plaza " + plaza.getNumeroPlaza(),
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);

            cargarPlazas();
        });

        add(panel);
        setVisible(true);
    }

    private void cargarPlazas() {
        comboPlazas.removeAllItems();
        for (Plaza plaza : gestionarEstacionamiento.getPlazas()) {
            comboPlazas.addItem(plaza);
        }
    }
}
