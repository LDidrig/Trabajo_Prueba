package Interfaces;

import Modelos.RolUsuario;
import Modelos.Usuario;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class PanelGestionEmpleados extends JFrame {
    private String rutaArchivo;
    private List<Usuario> usuarios;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    public PanelGestionEmpleados(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
        this.usuarios = new ArrayList<>();

        setTitle("Gestión de Empleados");
        setSize(750, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(new Color(245, 248, 250));

        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBusqueda.setBackground(new Color(245, 248, 250));
        panelBusqueda.setBorder(BorderFactory.createEmptyBorder(10, 20, 0, 20));

        JLabel lblBuscar = new JLabel("Buscar usuario:");
        JTextField campoBuscar = new JTextField(15);
        JButton btnBuscar = new JButton("Buscar");

        btnBuscar.setBackground(new Color(40, 167, 69));
        btnBuscar.setForeground(Color.WHITE);
        btnBuscar.setFocusPainted(false);

        panelBusqueda.add(lblBuscar);
        panelBusqueda.add(campoBuscar);
        panelBusqueda.add(btnBuscar);

        add(panelBusqueda, BorderLayout.NORTH);

        modeloTabla = new DefaultTableModel(new Object[]{"Usuario", "Rol"}, 0);
        tabla = new JTable(modeloTabla);
        tabla.setRowHeight(24);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        tabla.getTableHeader().setBackground(new Color(220, 230, 240));
        tabla.setGridColor(new Color(200, 200, 200));
        ((DefaultTableCellRenderer) tabla.getDefaultRenderer(Object.class)).setHorizontalAlignment(SwingConstants.CENTER);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createTitledBorder("Usuarios registrados"));
        add(scroll, BorderLayout.CENTER);

        JPanel panelAlta = new JPanel(new GridBagLayout());
        panelAlta.setBorder(new EmptyBorder(10, 20, 10, 20));
        panelAlta.setBackground(new Color(250, 252, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField campoUsuario = new JTextField();
        JPasswordField campoClave = new JPasswordField();
        JPasswordField campoRepetirClave = new JPasswordField();
        JCheckBox chkMostrarClave = new JCheckBox("Mostrar contraseña");

        JComboBox<RolUsuario> comboRol = new JComboBox<>(new RolUsuario[]{
                RolUsuario.ACCESO, RolUsuario.CUENTAS, RolUsuario.GERENTE
        });

        JButton btnAgregar = new JButton("Agregar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnModificar = new JButton("Modificar");

        Font labelFont = new Font("Segoe UI", Font.PLAIN, 14);
        JLabel lblUsuario = new JLabel("Usuario:");
        JLabel lblClave = new JLabel("Contraseña:");
        JLabel lblRepetir = new JLabel("Repetir contraseña:");
        JLabel lblRol = new JLabel("Rol:");

        lblUsuario.setFont(labelFont);
        lblClave.setFont(labelFont);
        lblRepetir.setFont(labelFont);
        lblRol.setFont(labelFont);

        gbc.gridx = 0; gbc.gridy = 0;
        panelAlta.add(lblUsuario, gbc);
        gbc.gridx = 1;
        panelAlta.add(campoUsuario, gbc);

        gbc.gridx = 2;
        panelAlta.add(lblClave, gbc);
        gbc.gridx = 3;
        panelAlta.add(campoClave, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panelAlta.add(lblRepetir, gbc);
        gbc.gridx = 1;
        panelAlta.add(campoRepetirClave, gbc);

        gbc.gridx = 2;
        panelAlta.add(chkMostrarClave, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panelAlta.add(lblRol, gbc);
        gbc.gridx = 1;
        panelAlta.add(comboRol, gbc);

        gbc.gridx = 2;
        panelAlta.add(btnAgregar, gbc);
        gbc.gridx = 3;
        panelAlta.add(btnEliminar, gbc);

        gbc.gridx = 2; gbc.gridy = 3;
        gbc.gridwidth = 2;
        panelAlta.add(btnModificar, gbc);

        btnAgregar.setBackground(new Color(0, 123, 255));
        btnAgregar.setForeground(Color.WHITE);
        btnEliminar.setBackground(new Color(220, 53, 69));
        btnEliminar.setForeground(Color.WHITE);
        btnModificar.setBackground(new Color(255, 193, 7));
        btnModificar.setForeground(Color.BLACK);
        btnAgregar.setFocusPainted(false);
        btnEliminar.setFocusPainted(false);
        btnModificar.setFocusPainted(false);

        add(panelAlta, BorderLayout.SOUTH);

        chkMostrarClave.addActionListener(e -> {
            boolean mostrar = chkMostrarClave.isSelected();
            campoClave.setEchoChar(mostrar ? (char) 0 : '•');
            campoRepetirClave.setEchoChar(mostrar ? (char) 0 : '•');
        });

        btnAgregar.addActionListener(e -> {
            String usuario = campoUsuario.getText().trim();
            String clave = new String(campoClave.getPassword()).trim();
            String repetir = new String(campoRepetirClave.getPassword()).trim();
            RolUsuario rol = (RolUsuario) comboRol.getSelectedItem();

            if (usuario.isEmpty() || clave.isEmpty() || repetir.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.");
                return;
            }

            if (!clave.equals(repetir)) {
                JOptionPane.showMessageDialog(this, "Las contraseñas no coinciden.");
                return;
            }

            if (usuarios.stream().anyMatch(u -> u.getNombreUsuario().equalsIgnoreCase(usuario))) {
                JOptionPane.showMessageDialog(this, "Ese nombre de usuario ya existe.");
                return;
            }

            Usuario nuevo = new Usuario(usuario, clave, rol);
            usuarios.add(nuevo);
            modeloTabla.addRow(new Object[]{usuario, rol});
            guardarUsuarios();
            campoUsuario.setText("");
            campoClave.setText("");
            campoRepetirClave.setText("");
            JOptionPane.showMessageDialog(this, "Empleado agregado correctamente.");
        });

        btnEliminar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0) {
                String usuario = (String) modeloTabla.getValueAt(fila, 0);
                usuarios.removeIf(u -> u.getNombreUsuario().equals(usuario));
                modeloTabla.removeRow(fila);
                guardarUsuarios();
            } else {
                JOptionPane.showMessageDialog(this, "Seleccioná un usuario para eliminar.");
            }
        });

        btnModificar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0) {
                String nombreUsuario = (String) modeloTabla.getValueAt(fila, 0);
                Usuario usuario = usuarios.stream()
                        .filter(u -> u.getNombreUsuario().equals(nombreUsuario))
                        .findFirst().orElse(null);

                if (usuario != null) {
                    String nuevaClave = JOptionPane.showInputDialog(this, "Nueva contraseña para " + nombreUsuario + ":");
                    if (nuevaClave != null && !nuevaClave.trim().isEmpty()) {
                        RolUsuario nuevoRol = (RolUsuario) JOptionPane.showInputDialog(
                                this,
                                "Seleccioná nuevo rol:",
                                "Modificar Rol",
                                JOptionPane.PLAIN_MESSAGE,
                                null,
                                RolUsuario.values(),
                                usuario.getRol()
                        );

                        usuario.setClave(nuevaClave.trim());
                        usuario.setRol(nuevoRol);
                        guardarUsuarios();
                        cargarUsuarios();
                        JOptionPane.showMessageDialog(this, "Usuario modificado correctamente.");
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccioná un usuario para modificar.");
            }

            
            
        });


        btnBuscar.addActionListener(e -> {
            String texto = campoBuscar.getText().trim().toLowerCase();
            modeloTabla.setRowCount(0);
        
            if (texto.isEmpty()) {
                for (Usuario u : usuarios) {
                    modeloTabla.addRow(new Object[]{u.getNombreUsuario(), u.getRol()});
                }
            } else {
                for (Usuario u : usuarios) {
                    if (u.getNombreUsuario().equalsIgnoreCase(texto)) {
                        modeloTabla.addRow(new Object[]{u.getNombreUsuario(), u.getRol()});
                    }
                }
                if (modeloTabla.getRowCount() == 0) {
                    JOptionPane.showMessageDialog(this, "No se encontró ningún usuario con ese nombre.");
                }
            }
        });


        cargarUsuarios();
        setVisible(true);
    }

    

    private void cargarUsuarios() {
        usuarios.clear();
        modeloTabla.setRowCount(0);
        try (BufferedReader reader = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] partes = linea.split(";");
                if (partes.length == 3) {
                    Usuario u = new Usuario(partes[0], partes[1], RolUsuario.valueOf(partes[2]));
                    usuarios.add(u);
                    modeloTabla.addRow(new Object[]{u.getNombreUsuario(), u.getRol()});
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "No se pudo leer el archivo de usuarios.");
        }
    }

    private void guardarUsuarios() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(rutaArchivo))) {
            for (Usuario u : usuarios) {
                writer.write(u.getNombreUsuario() + ";" + u.getContraseña() + ";" + u.getRol());
                writer.newLine();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al guardar los usuarios.");
        }
    }
}