package Interfaces;

import Gestores.*;
import Modelos.*;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PanelConsultarVehiculo extends JFrame {
    private JTable tablaVehiculos;
    private DefaultTableModel modeloTabla;
    private JTextField txtFiltro;

    public PanelConsultarVehiculo(GestorClientes gestorClientes) {
        setTitle("Consultar Vehículos");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245, 245, 245));

        JLabel titulo = new JLabel("Listado de Vehículos", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        panel.add(titulo, BorderLayout.NORTH);

        JPanel panelFiltro = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelFiltro.setBackground(new Color(245, 245, 245));
        panelFiltro.add(new JLabel("Filtrar por patente o legajo:"));

        txtFiltro = new JTextField(12);
        txtFiltro.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panelFiltro.add(txtFiltro);

        JButton btnFiltrar = new JButton("Buscar");
        btnFiltrar.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btnFiltrar.setBackground(new Color(70, 130, 180));
        btnFiltrar.setForeground(Color.WHITE);
        btnFiltrar.setFocusPainted(false);
        panelFiltro.add(btnFiltrar);

        JButton btnModificar = new JButton("Modificar");
        btnModificar.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btnModificar.setBackground(new Color(255, 193, 7));
        btnModificar.setForeground(Color.WHITE);
        btnModificar.setFocusPainted(false);
        panelFiltro.add(btnModificar);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btnEliminar.setBackground(new Color(220, 53, 69));
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setFocusPainted(false);
        panelFiltro.add(btnEliminar);

        panel.add(panelFiltro, BorderLayout.PAGE_START);

        String[] columnas = {"Patente", "Marca", "Modelo", "Año", "Color", "Dueño"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaVehiculos = new JTable(modeloTabla);
        tablaVehiculos.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tablaVehiculos.setRowHeight(24);
        JScrollPane scroll = new JScrollPane(tablaVehiculos);
        panel.add(scroll, BorderLayout.CENTER);

        cargarTodosLosVehiculos(gestorClientes);

        btnFiltrar.addActionListener(ev -> {
            String texto = txtFiltro.getText().trim().toUpperCase();
            modeloTabla.setRowCount(0);

            if (texto.isEmpty()) {
                cargarTodosLosVehiculos(gestorClientes);
                return;
            }

            try {
                int legajo = Integer.parseInt(texto);
                Cliente cliente = gestorClientes.buscarPorLegajo(legajo);
                if (cliente != null) {
                    cargarVehiculosDeCliente(cliente);
                } else {
                    JOptionPane.showMessageDialog(this,
                            "No se encontró un cliente con el legajo " + legajo,
                            "Cliente no encontrado", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                Cliente cliente = gestorClientes.buscarPorPatente(texto);
                if (cliente != null) {
                    Vehiculo v = cliente.getCuenta().getVehiculo().stream()
                            .filter(veh -> veh.getPatente().equalsIgnoreCase(texto))
                            .findFirst().orElse(null);
                    if (v != null) {
                        cargarVehiculo(v, cliente);
                    }
                } else {
                    JOptionPane.showMessageDialog(this,
                            "No se encontró un vehículo con la patente " + texto,
                            "Vehículo no encontrado", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        btnEliminar.addActionListener(evt -> {
            int fila = tablaVehiculos.getSelectedRow();
            if (fila >= 0) {
                String patente = (String) modeloTabla.getValueAt(fila, 0);
                int confirm = JOptionPane.showConfirmDialog(this,
                        "¿Eliminar el vehículo con patente " + patente + "?",
                        "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    if (gestorClientes.eliminarVehiculo(patente)) {
                        modeloTabla.removeRow(fila);
                        JOptionPane.showMessageDialog(this, "Vehículo eliminado correctamente.");
                    } else {
                        JOptionPane.showMessageDialog(this, "No se pudo eliminar el vehículo.");
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccioná un vehículo para eliminar.");
            }
        });

        btnModificar.addActionListener(evt2 -> {
            int fila = tablaVehiculos.getSelectedRow();
            if (fila >= 0) {
                String patente = (String) modeloTabla.getValueAt(fila, 0);
                Cliente cliente = gestorClientes.buscarPorPatente(patente);
                if (cliente != null) {
                    Vehiculo v = cliente.getCuenta().getVehiculo().stream()
                            .filter(veh -> veh.getPatente().equalsIgnoreCase(patente))
                            .findFirst().orElse(null);
                    if (v != null) {
                        String nuevoModelo = JOptionPane.showInputDialog(this, "Nuevo modelo:", v.getModelo());
                        String nuevaMarca = JOptionPane.showInputDialog(this, "Nueva marca:", v.getMarca());
                        String nuevoAñoStr = JOptionPane.showInputDialog(this, "Nuevo año:", v.getAño());
                        String nuevoColor = JOptionPane.showInputDialog(this, "Nuevo color:", v.getColor());

                        try {
                            int nuevoAño = Integer.parseInt(nuevoAñoStr);
                            if (gestorClientes.modificarVehiculo(patente, nuevoModelo, nuevaMarca, nuevoAño, nuevoColor)) {
                                cargarTodosLosVehiculos(gestorClientes);
                                JOptionPane.showMessageDialog(this, "Vehículo modificado correctamente.");
                            } else {
                                JOptionPane.showMessageDialog(this, "No se pudo modificar el vehículo.");
                            }
                        } catch (NumberFormatException ex) {
                            JOptionPane.showMessageDialog(this, "Año inválido.");
                        }
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccioná un vehículo para modificar.");
            }
        });

        add(panel);
        setVisible(true);
    }

    private void cargarTodosLosVehiculos(GestorClientes gestorClientes) {
        modeloTabla.setRowCount(0);
        for (Cliente c : gestorClientes.getClientes()) {
            for (Vehiculo v : c.getCuenta().getVehiculo()) {
                cargarVehiculo(v, c);
            }
        }
    }

    private void cargarVehiculosDeCliente(Cliente cliente) {
        modeloTabla.setRowCount(0);
        for (Vehiculo v : cliente.getCuenta().getVehiculo()) {
            cargarVehiculo(v, cliente);
        }
    }

    private void cargarVehiculo(Vehiculo v, Cliente dueño) {
        modeloTabla.addRow(new Object[]{
                v.getPatente(),
                v.getMarca(),
                v.getModelo(),
                v.getAño(),
                v.getColor(),
                dueño.getNombre() + " " + dueño.getApellido() + " (Legajo " + dueño.getLegajo() + ")"
        });
    }
}