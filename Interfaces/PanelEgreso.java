package Interfaces;

import Gestores.*;
import Modelos.*;
import java.awt.*;
import javax.swing.*;

public class PanelEgreso extends JFrame {
    private GestorClientes gestorClientes;
    private GestorIngresoEgreso gestor;

    public PanelEgreso(GestorIngresoEgreso gestor, GestorClientes gestorClientes) {
        this.gestor = gestor;
        this.gestorClientes = gestorClientes;

        setTitle("Registrar Egreso");
        setSize(450, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 245));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Registrar Egreso");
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
        gbc.gridx = 0;
        panel.add(lblPatente, gbc);

        JTextField txtPatente = new JTextField(15);
        txtPatente.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 1;
        panel.add(txtPatente, gbc);

        JLabel lblPago = new JLabel("Método de Pago:");
        lblPago.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(lblPago, gbc);

        JComboBox<String> comboPago = new JComboBox<>();
        comboPago.addItem("Efectivo");
        comboPago.addItem("CuentaCorriente");
        comboPago.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 1;
        panel.add(comboPago, gbc);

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
            String patente = txtPatente.getText().trim();
            String metodoPagoStr = (String) comboPago.getSelectedItem();
            IngresoEgreso ingreso = gestor.buscarIngresoActivoPorPatente(patente);

            MetodoPago metodo = metodoPagoStr.equals("Efectivo")
                    ? new MetodoPago("Efectivo")
                    : new MetodoPago("Cuenta Corriente");
                    
            if (ingreso == null) {
                JOptionPane.showMessageDialog(this,
                        "No se encontró ingreso activo para la patente: " + patente,
                        "Patente no encontrada",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (!gestorClientes.existeClienteConPatente(patente)
                    && metodo.getNombre().equalsIgnoreCase("Cuenta Corriente")) {
                JOptionPane.showMessageDialog(this,
                        "La patente no está asociada a un cliente. Solo se acepta pago en efectivo.",
                        "Cuenta no disponible",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!gestorClientes.existeClienteConPatente(patente)
                    && metodo.getNombre().equalsIgnoreCase("Efectivo")) {
                        gestor.registrarEgreso(patente, metodo);
                            JOptionPane.showMessageDialog(this,
                            "Egreso registrado correctamente para la patente: " + patente,
                            "Éxito",
                            JOptionPane.INFORMATION_MESSAGE); 
                return;
            }



            Cliente cliente = gestorClientes.buscarPorPatente(patente);
            double saldoCliente = gestorClientes.buscarPorPatente(patente).getCuenta().getSaldo();
            double tarifaCliente = ingreso.getTarifa().getTarifaBase()*cliente.getTipoCliente().getDescuento();

            if (metodo.getNombre().equalsIgnoreCase("Cuenta Corriente") && saldoCliente < tarifaCliente){
                JOptionPane.showMessageDialog(this,
                         "Saldo en cuenta corriente insuficiente, debera abonar en efectivo.",
                        "Saldo insuficiente",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }
            
        
            gestor.registrarEgreso(patente, metodo);

            JOptionPane.showMessageDialog(this,
                    "Egreso registrado correctamente para la patente: " + patente,
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        add(panel);
        setVisible(true);
    }
}
