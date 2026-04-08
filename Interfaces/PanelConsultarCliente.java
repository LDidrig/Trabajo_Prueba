package Interfaces;

import Gestores.GestorClientes;
import Modelos.Cliente;
import Modelos.TipoCliente;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PanelConsultarCliente extends JFrame {
    private JTable tablaClientes;
    private DefaultTableModel modeloTabla;
    private JTextField txtFiltro;

    public PanelConsultarCliente(GestorClientes gestorClientes) {
        setTitle("Consultar Clientes");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245, 245, 245));

        JLabel titulo = new JLabel("Listado de Clientes", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        panel.add(titulo, BorderLayout.NORTH);

        JPanel panelFiltro = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelFiltro.setBackground(new Color(245, 245, 245));
        panelFiltro.add(new JLabel("Filtrar por legajo:"));

        txtFiltro = new JTextField(10);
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

        JButton btnVerRecargas = new JButton("Ver Recargas");
        btnVerRecargas.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btnVerRecargas.setBackground(new Color(40, 167, 69));
        btnVerRecargas.setForeground(Color.WHITE);
        btnVerRecargas.setFocusPainted(false);
        panelFiltro.add(btnVerRecargas);

        panel.add(panelFiltro, BorderLayout.PAGE_START);


        String[] columnas = {"Legajo", "Nombre", "Apellido", "Tipo", "Descuento", "Saldo"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaClientes = new JTable(modeloTabla);
        tablaClientes.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tablaClientes.setRowHeight(24);
        JScrollPane scroll = new JScrollPane(tablaClientes);
        panel.add(scroll, BorderLayout.CENTER);

        cargarClientes(gestorClientes.getClientes());

        btnFiltrar.addActionListener(ev -> {
            String texto = txtFiltro.getText().trim();
            if (texto.isEmpty()) {
                cargarClientes(gestorClientes.getClientes());
                return;
            }

            try {
                int legajo = Integer.parseInt(texto);
                Cliente cliente = gestorClientes.buscarPorLegajo(legajo);
                if (cliente != null) {
                    cargarClientes(List.of(cliente));
                } else {
                    modeloTabla.setRowCount(0);
                    JOptionPane.showMessageDialog(this,
                            "No se encontró un cliente con el legajo " + legajo,
                            "Cliente no encontrado",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Ingrese un número de legajo válido.",
                        "Entrada inválida",
                        JOptionPane.WARNING_MESSAGE);
            }
        });

        btnEliminar.addActionListener(evt -> {
            int fila = tablaClientes.getSelectedRow();
            if (fila >= 0) {
                int legajo = (int) modeloTabla.getValueAt(fila, 0);
                int confirm = JOptionPane.showConfirmDialog(this,
                        "¿Estás seguro de que querés eliminar al cliente con legajo " + legajo + "?",
                        "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    if (gestorClientes.eliminarCliente(legajo)) {
                        modeloTabla.removeRow(fila);
                        JOptionPane.showMessageDialog(this, "Cliente eliminado correctamente.");
                    } else {
                        JOptionPane.showMessageDialog(this, "No se pudo eliminar el cliente.");
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccioná un cliente para eliminar.");
            }
        });

        btnModificar.addActionListener(evt2 -> {
            int fila = tablaClientes.getSelectedRow();
            if (fila >= 0) {
                int legajo = (int) modeloTabla.getValueAt(fila, 0);
                Cliente cliente = gestorClientes.buscarPorLegajo(legajo);
                if (cliente != null) {
                    String nuevoNombre = JOptionPane.showInputDialog(this, "Nuevo nombre:", cliente.getNombre());
                    String nuevoApellido = JOptionPane.showInputDialog(this, "Nuevo apellido:", cliente.getApellido());
        
                    JComboBox<TipoCliente> comboTipo = new JComboBox<>();
                    comboTipo.addItem(new TipoCliente("Estudiante", 0.5));
                    comboTipo.addItem(new TipoCliente("Docente", 0.8));
                    comboTipo.addItem(new TipoCliente("No Docente", 0.9));
                    comboTipo.setSelectedItem(cliente.getTipoCliente());
        
                    JPanel panelTipo = new JPanel();
                    panelTipo.add(new JLabel("Tipo de cliente:"));
                    panelTipo.add(comboTipo);
        
                    int opcion = JOptionPane.showConfirmDialog(this, panelTipo, "Modificar tipo", JOptionPane.OK_CANCEL_OPTION);
        
                    if (nuevoNombre != null && nuevoApellido != null && opcion == JOptionPane.OK_OPTION) {
                        TipoCliente nuevoTipo = (TipoCliente) comboTipo.getSelectedItem();
                        if (gestorClientes.modificarCliente(legajo, nuevoNombre, nuevoApellido, nuevoTipo)) {
                            cargarClientes(gestorClientes.getClientes());
                            JOptionPane.showMessageDialog(this, "Cliente modificado correctamente.");
                        } else {
                            JOptionPane.showMessageDialog(this, "No se pudo modificar el cliente.");
                        }
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccioná un cliente para modificar.");
            }
        });

        btnVerRecargas.addActionListener(evt -> {
            int fila = tablaClientes.getSelectedRow();
            if (fila >= 0) {
                int legajo = (int) modeloTabla.getValueAt(fila, 0);
                Cliente cliente = gestorClientes.buscarPorLegajo(legajo);
                if (cliente != null) {
                    new VentanaRecargasCliente(gestorClientes, legajo);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccioná un cliente para ver sus recargas.");
            }
        });



        add(panel);
        setVisible(true);
    }

    private void cargarClientes(List<Cliente> clientes) {
        modeloTabla.setRowCount(0);
        for (Cliente c : clientes) {
            modeloTabla.addRow(new Object[]{
                    c.getLegajo(),
                    c.getNombre(),
                    c.getApellido(),
                    c.getTipoCliente().getNombre(),
                    (100 - c.getTipoCliente().getDescuento() * 100) + "%",
                    "$" + c.getCuenta().getSaldo()
            });
        }
    }


}