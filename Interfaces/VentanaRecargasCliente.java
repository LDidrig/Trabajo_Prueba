package Interfaces;

import Gestores.*;
import Modelos.*;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class VentanaRecargasCliente extends JFrame {
    private JTable tablaRecargas;
    private DefaultTableModel modeloTabla;
    private GestorClientes gestorClientes;

    public VentanaRecargasCliente(GestorClientes gestorClientes, int legajoCliente) {
        setTitle("Recargas del cliente " + legajoCliente);
        setSize(600, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                gestorClientes.exportarRecargasAlCerrar();
            }
        });
        

        gestorClientes.importarRecargasDesdeArchivo("recargas.txt");

    
        JPanel panel = new JPanel(new BorderLayout());
        JLabel titulo = new JLabel("Historial de Recargas", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        panel.add(titulo, BorderLayout.NORTH);

        String[] columnas = {"N° Operación", "Fecha", "Monto"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaRecargas = new JTable(modeloTabla);
        tablaRecargas.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tablaRecargas.setRowHeight(24);
        JScrollPane scroll = new JScrollPane(tablaRecargas);
        panel.add(scroll, BorderLayout.CENTER);

        cargarRecargas(gestorClientes.getRecargasPorLegajo(legajoCliente));

        add(panel);
        setVisible(true);
    }

    private void cargarRecargas(List<Recarga> recargas) {
        modeloTabla.setRowCount(0);
        for (Recarga r : recargas) {
            modeloTabla.addRow(new Object[]{
                    r.getNroOperacion(),
                    r.getFechaRecarga(),
                    "$" + r.getMonto()
            });
        }

        
    }
}