package Interfaces;

import Gestores.*;
import Modelos.*;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PanelMovimientos extends JFrame {
    private DefaultTableModel modelo;
    private JTable tabla;
    private JTextField txtFiltro;
    private GestorIngresoEgreso gestorMovimientos;
    private GestorClientes gestorClientes;

    public PanelMovimientos(GestorIngresoEgreso gestorMovimientos, GestorClientes gestorClientes) {
        this.gestorMovimientos = gestorMovimientos;
        this.gestorClientes = gestorClientes;

        setTitle("Movimientos");
        setSize(800, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245, 245, 245));

        JLabel titulo = new JLabel("Movimientos del Estacionamiento", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        panel.add(titulo, BorderLayout.NORTH);

        JPanel panelFiltro = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelFiltro.setBackground(new Color(245, 245, 245));
        panelFiltro.add(new JLabel("Filtrar por patente:"));

        txtFiltro = new JTextField(10);
        txtFiltro.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panelFiltro.add(txtFiltro);

        JButton btnFiltrar = new JButton("Buscar");
        btnFiltrar.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btnFiltrar.setBackground(new Color(70, 130, 180));
        btnFiltrar.setForeground(Color.WHITE);
        btnFiltrar.setFocusPainted(false);
        panelFiltro.add(btnFiltrar);

        panel.add(panelFiltro, BorderLayout.PAGE_START);

        String[] columnas = {"Patente", "Plaza", "Ingreso", "Egreso", "Cuenta Corriente", "Monto Cobrado", "Método de Pago"};
        modelo = new DefaultTableModel(columnas, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tabla.setRowHeight(25);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        tabla.getTableHeader().setBackground(new Color(70, 130, 180));
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.setAutoCreateRowSorter(true);

        JScrollPane scrollPane = new JScrollPane(tabla);
        panel.add(scrollPane, BorderLayout.CENTER);

        btnFiltrar.addActionListener(e -> {
            String filtro = txtFiltro.getText().trim().toUpperCase();
            if (filtro.isEmpty()) {
                cargarMovimientos(gestorMovimientos.getMovimientos());
            } else {
                List<IngresoEgreso> filtrados = gestorMovimientos.getMovimientos().stream()
                        .filter(m -> m.getPatente().toUpperCase().equals(filtro))
                        .collect(Collectors.toList());
                cargarMovimientos(filtrados);
            }
        });

        cargarMovimientos(gestorMovimientos.getMovimientos());

        add(panel);
        setVisible(true);
    }

    private void cargarMovimientos(List<IngresoEgreso> movimientos) {
        modelo.setRowCount(0);
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        for (IngresoEgreso m : movimientos) {
            String ingreso = m.getFechaIngreso().format(formato);
            String egreso = (m.getFechaEgreso() != null) ? m.getFechaEgreso().format(formato) : "Pendiente";

            Cliente cliente = gestorClientes.buscarPorPatente(m.getPatente());
            boolean tieneCuenta = (cliente != null && cliente.getCuenta() != null);
            String estadoCuenta = tieneCuenta ? "Sí" : "No";

            String monto = (m.getFechaEgreso() != null && m.getCobro() != null)
                    ? "$" + m.getCobro().getTarifa()
                    : "-";

            String metodoPago = (m.getCobro() != null && m.getCobro().getMetodoPago() != null)
                    ? m.getCobro().getMetodoPago().getNombre()
                    : "-";

            Object[] fila = {m.getPatente(), m.getPlaza().getNumeroPlaza(), ingreso, egreso, estadoCuenta, monto, metodoPago};
            modelo.addRow(fila);
        }
    }
}