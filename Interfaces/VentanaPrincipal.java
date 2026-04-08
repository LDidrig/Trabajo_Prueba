package Interfaces;


import Gestores.*;
import Modelos.*;
import java.awt.*;
import javax.swing.*;

public class VentanaPrincipal extends JFrame {
    private GestorClientes gestorClientes;
    private GestorIngresoEgreso gestorIngresoEgreso;
    private GestionarEstacionamiento gestorEstacionamiento;
    private GestorUsuarios gestorUsuarios;

    private JTextField campoUsuario;
    private JPasswordField campoContraseña;

    public VentanaPrincipal() {
        gestorClientes = new GestorClientes();
        gestorEstacionamiento = new GestionarEstacionamiento(200);
        gestorIngresoEgreso = new GestorIngresoEgreso(gestorClientes, gestorEstacionamiento);
        gestorUsuarios = new GestorUsuarios("usuarios.txt");

        gestorClientes.importarDesdeArchivo("clientes.txt");
        gestorClientes.importarVehiculosDesdeArchivo("vehiculos.txt");
        gestorIngresoEgreso.importarMovimientosDesdeArchivo();

        setTitle("Login - Sistema de Estacionamiento");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 300);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 245));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblUsuario = new JLabel("Usuario:");
        campoUsuario = new JTextField(15);
        JLabel lblContraseña = new JLabel("Contraseña:");
        campoContraseña = new JPasswordField(15);
        JButton btnLogin = new JButton("Ingresar");

        btnLogin.addActionListener(e -> validarLogin());

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(lblUsuario, gbc);
        gbc.gridx = 1;
        panel.add(campoUsuario, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(lblContraseña, gbc);
        gbc.gridx = 1;
        panel.add(campoContraseña, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        panel.add(btnLogin, gbc);

        add(panel);
        setVisible(true);

    }

    private void validarLogin() {
        String usuario = campoUsuario.getText();
        String clave = new String(campoContraseña.getPassword());

        Usuario u = gestorUsuarios.validarLogin(usuario, clave);
        if (u != null) {
            dispose(); // cerrar login
            abrirVentanaPorRol(u);
        } else {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos");
        }
    }

    private void abrirVentanaPorRol(Usuario u) {
        switch (u.getRol()) {
            case ACCESO:
                new VentanaAcceso(gestorClientes, gestorIngresoEgreso, gestorEstacionamiento);
                break;
            case CUENTAS:
                new VentanaCuentas(gestorClientes);
                break;
            case GERENTE:
                new VentanaGerente(gestorClientes, gestorIngresoEgreso,gestorEstacionamiento);
                break;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaPrincipal());
    }
}