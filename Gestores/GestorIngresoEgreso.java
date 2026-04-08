package Gestores;

import Modelos.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class GestorIngresoEgreso {
    private List<IngresoEgreso> movimientos;
    private GestorClientes gestorClientes;
    private GestionarEstacionamiento gestorEstacionamiento;


    public GestorIngresoEgreso(GestorClientes gestorClientes, GestionarEstacionamiento gestionarEstacionamiento) {
        this.gestorClientes = gestorClientes;
        this.movimientos = new ArrayList<>();
        this.gestorEstacionamiento = gestionarEstacionamiento;
    }

    public void registrarIngreso(Plaza plaza, String patente) {
        IngresoEgreso ingreso = new IngresoEgreso(LocalDateTime.now(), plaza, patente);
        plaza.setEstado("Ocupada");
        movimientos.add(ingreso);
    }

    public IngresoEgreso buscarIngresoActivoPorPatente(String patente) {
        return movimientos.stream()
                .filter(m -> m.getPatente().equalsIgnoreCase(patente) && m.getFechaEgreso() == null)
                .reduce((first, second) -> second) // toma el último sin egreso
                .orElse(null);
    }

    public void registrarEgreso(String patente, MetodoPago metodoPago) {
        IngresoEgreso ingreso = buscarIngresoActivoPorPatente(patente); // busca cual es el ingreso por la patente ingresada
        Cliente cliente = gestorClientes.buscarPorPatente(patente);
        ingreso.getPlaza().setEstado("Libre");
        if (cliente != null) {
            double saldoCliente = cliente.getCuenta().getSaldo();
            double tarifa = cliente.getTipoCliente().getDescuento()*ingreso.getTarifa().getTarifaBase();
            if (metodoPago.getNombre().equalsIgnoreCase("Cuenta corriente")) {
                CuentaCorriente cuenta = cliente.getCuenta();
                cuenta.setSaldo(saldoCliente - tarifa);
            }
            Cobro cobro = new Cobro(Cobro.gentNroOperacionGlobal(), LocalDateTime.now(), tarifa, metodoPago);
            ingreso.setCobro(cobro);
            ingreso.setFechaEgreso(LocalDateTime.now());
        } else {
            Cobro cobro = new Cobro(Cobro.gentNroOperacionGlobal(), LocalDateTime.now(),
                    ingreso.getTarifa().getTarifaBase(), metodoPago);
            ingreso.setCobro(cobro);
            ingreso.setFechaEgreso(LocalDateTime.now());
        }
        ingreso.getPlaza().setEstado("Libre");
    }


    public List<IngresoEgreso> getMovimientos() {
        return movimientos;
    }

    public void exportarMovimientosAlCerrar() {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter("movimientos.txt"))) {
        for (IngresoEgreso m : movimientos) {
            String ingresoLine = "Ingreso;" + m.getFechaIngreso() + ";" + m.getPatente() + ";" + m.getPlaza().getNumeroPlaza();
            writer.write(ingresoLine);
            writer.newLine();

            if (m.getFechaEgreso() != null && m.getCobro() != null) {
                String egresoLine = "Egreso;" + m.getFechaEgreso() + ";" + m.getPatente() + ";" +
                        m.getPlaza().getNumeroPlaza() + ";" +
                        m.getCobro().getMetodoPago().getNombre() + ";" +
                        m.getCobro().getTarifa() + ";" +
                        m.getCobro().getNroOperacion();
                writer.write(egresoLine);
                writer.newLine();
            }
        }
    } catch (IOException e) {
        System.err.println("Error al guardar movimientos: " + e.getMessage());
        }
    }


    public void importarMovimientosDesdeArchivo() {
        try (BufferedReader reader = new BufferedReader(new FileReader("movimientos.txt"))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] partes = linea.split(";");
                if (partes[0].equals("Ingreso") && partes.length == 4) {
                    LocalDateTime fechaIngreso = LocalDateTime.parse(partes[1]);
                    String patente = partes[2];
                    int numeroPlaza = Integer.parseInt(partes[3]);
                    Plaza plaza = gestorEstacionamiento.buscarPlazaPorNumero(numeroPlaza);
    
                    IngresoEgreso ingreso = new IngresoEgreso(fechaIngreso, plaza, patente);
                    movimientos.add(ingreso);
                    plaza.setEstado("Ocupada");


                } else if (partes[0].equals("Egreso") && partes.length == 7) {
                    LocalDateTime fechaEgreso = LocalDateTime.parse(partes[1]);
                    String patente = partes[2];
                    int numeroPlaza = Integer.parseInt(partes[3]);
                    Plaza plaza = gestorEstacionamiento.buscarPlazaPorNumero(numeroPlaza);
                    MetodoPago metodo = new MetodoPago(partes[4]);
                    double monto = Double.parseDouble(partes[5]);
                    String nroOperacion = partes[6];
                    int numeroOperacion = Integer.parseInt(nroOperacion);

    
                    IngresoEgreso ingreso = buscarIngresoActivoPorPatente(patente);
                    if (ingreso != null) {
                        ingreso.setFechaEgreso(fechaEgreso);
                        ingreso.setCobro(new Cobro(numeroOperacion, fechaEgreso, monto, metodo));
                        ingreso.getPlaza().setEstado("Libre");
                    }
                }
            }

        } catch (IOException e) {
            System.err.println("Error al leer movimientos: " + e.getMessage());
        }
    }
    

}