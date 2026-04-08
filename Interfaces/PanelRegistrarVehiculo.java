package Interfaces;

import Gestores.GestorClientes;
import Modelos.Cliente;
import java.awt.*;
import javax.swing.*;

public class PanelRegistrarVehiculo extends JFrame {

    public PanelRegistrarVehiculo(GestorClientes gestorClientes) {
        setTitle("Registrar Vehículo");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        GridBagConstraints gbcLabel = new GridBagConstraints();
        GridBagConstraints gbcCampo = new GridBagConstraints();

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 245));
        gbcLabel.insets = new Insets(10, 15, 10, 15);
        gbcLabel.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Registrar Vehículo");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        gbcLabel.gridx = 0;
        gbcLabel.gridy = 0;
        gbcLabel.gridwidth = 2;
        panel.add(titulo, gbcLabel);

        JLabel lblLegajo = new JLabel("Legajo del cliente: ");
        JLabel lblPatente = new JLabel("Patente:");
        JLabel lblModelo = new JLabel("Modelo:");
        JLabel lblMarca = new JLabel("Marca:");
        JLabel lblAño = new JLabel("Año:");
        JLabel lblColor = new JLabel("Color:");

        JTextField txtLegajo = new JTextField();
        txtLegajo.setPreferredSize(new Dimension(150, 25));
        JTextField txtPatente = new JTextField();
        txtPatente.setPreferredSize(new Dimension(150, 25));
        JTextField txtModelo = new JTextField();
        txtModelo.setPreferredSize(new Dimension(150, 25));
        JTextField txtMarca = new JTextField();
        txtMarca.setPreferredSize(new Dimension(150, 25));
        JTextField txtAño = new JTextField();
        txtAño.setPreferredSize(new Dimension(150, 25));
        JTextField txtColor = new JTextField();
        txtColor.setPreferredSize(new Dimension(150, 25));

        JLabel[] labels = {lblLegajo, lblPatente, lblModelo, lblMarca, lblAño, lblColor};
        JTextField[] campos = {txtLegajo, txtPatente, txtModelo, txtMarca, txtAño, txtColor};

        for (int i = 0; i < labels.length; i++) {
            labels[i].setFont(new Font("Segoe UI", Font.PLAIN, 14));
            gbcCampo.gridx = 0;
            gbcCampo.gridy = i + 1;
            gbcCampo.gridwidth = 1;
            gbcCampo.anchor = GridBagConstraints.WEST;
            panel.add(labels[i], gbcCampo);
        

            campos[i].setFont(new Font("Segoe UI", Font.PLAIN, 14));
            gbcCampo.gridx = 1;
            panel.add(campos[i], gbcCampo);
        }

        // Botón Registrar
        GridBagConstraints gbcBoton = new GridBagConstraints();
        JButton btnRegistrar = new JButton("Registrar");
        btnRegistrar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnRegistrar.setBackground(new Color(70, 130, 180));
        gbcBoton.gridx = 0;
        gbcBoton.gridy = labels.length + 1;
        gbcBoton.gridwidth = 2; 
        gbcBoton.insets = new Insets(15, 15, 10, 15);
        gbcBoton.anchor = GridBagConstraints.CENTER; 
        btnRegistrar.setPreferredSize(new Dimension(150, 40));
        panel.add(btnRegistrar, gbcBoton);

        btnRegistrar.addActionListener(e -> {
            int legajo, año;
            try {
                legajo = Integer.parseInt(txtLegajo.getText().trim());
                año = Integer.parseInt(txtAño.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Legajo y año deben ser numéricos.",
                        "Error de entrada",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            Cliente cliente = gestorClientes.buscarPorLegajo(legajo);

            String patente = txtPatente.getText().trim();
            String modelo = txtModelo.getText().trim();
            String marca = txtMarca.getText().trim();
            String color = txtColor.getText().trim();

            if (patente.isEmpty() || modelo.isEmpty() || marca.isEmpty() || color.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Todos los campos deben estar completos.",
                        "Datos incompletos",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            boolean condicion = gestorClientes.registrarVehiculo(legajo, patente, modelo, marca, año, color);

            String resultado = "";
            if (condicion == true){
                resultado = "Vehículo registrado exitosamente:\n\n" +
                "Cliente: " + cliente.getNombre() + " " + cliente.getApellido() + "\n" +
                "Legajo: " + cliente.getLegajo() + "\n" +
                "Patente: " + patente + "\n" +
                "Modelo: " + modelo + "\n" +
                "Marca: " + marca + "\n" +
                "Año: " + año + "\n" +
                "Color: " + color;
            } else {
                resultado = "Error al registrar el vehiculo, verifique nuevamente los datos ingresados";
            }
            JOptionPane.showMessageDialog(this,
                    resultado,
                    resultado.startsWith("Vehículo registrado") ? "Registro confirmado" : "Error",
                    resultado.startsWith("Vehículo registrado") ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.WARNING_MESSAGE);
        });

        add(panel);
        setVisible(true);
    }
}
