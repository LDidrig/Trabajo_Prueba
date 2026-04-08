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
import java.util.stream.Collectors;

public class GestorClientes {
    private List<Cliente> clienteList;
    private List<Recarga> recargaList = new ArrayList<>();

    public GestorClientes() {
        this.clienteList = new ArrayList<>();
    }

    public boolean crearCliente(String nombre, String apellido, int legajo, TipoCliente tipoCliente) {
        if (buscarPorLegajo(legajo) != null) {
            return false;
        }
        Cliente nuevoCliente = new Cliente(nombre, apellido, legajo, tipoCliente);
        clienteList.add(nuevoCliente);

        return true;
    }

    public void recargarCuenta(int legajo, Double saldo) {
        Cliente cliente = buscarPorLegajo(legajo);
        if (cliente == null) return;
    
        double saldoActual = cliente.getCuenta().getSaldo();
        cliente.getCuenta().setSaldo(saldoActual + saldo);
    
        Recarga recarga = new Recarga(cliente, saldo);
        recargaList.add(recarga);

        exportarRecargasAlCerrar();
    }

    public List<Recarga> getRecargasPorCliente(Cliente cliente) {
    return recargaList.stream()
            .filter(r -> r.getCliente().getLegajo() == cliente.getLegajo())
            .collect(Collectors.toList());
        }

    public List<Recarga> getRecargasPorLegajo(int legajo) {
            return recargaList.stream()
                    .filter(r -> r.getCliente().getLegajo() == legajo)
                    .collect(Collectors.toList());
        }



    public boolean registrarVehiculo(int legajo, String patente, String modelo, String marca, int año, String color) {
        Cliente cliente = buscarPorLegajo(legajo);
        if (cliente == null) {
            return false;
        }
        if (existeClienteConPatente(patente)) {
            return false;
        }
        cliente.getCuenta().agregarVehiculo(patente, modelo, marca, año, color, legajo);
        return true;
    }

    public Cliente buscarPorLegajo(int legajo) {
        return clienteList.stream()
                .filter(c -> c.getLegajo() == legajo)
                .findFirst()
                .orElse(null);
    }

    public Cliente buscarPorPatente(String patente) {
        return clienteList.stream()
                .filter(c -> c.getCuenta().getVehiculo().stream()
                        .anyMatch(v -> v.getPatente().equalsIgnoreCase(patente)))
                .findFirst()
                .orElse(null);
    }

    public boolean existeClienteConPatente(String patente) {
        return clienteList.stream()
                .anyMatch(c -> c.getCuenta().getVehiculo().stream()
                        .anyMatch(v -> v.getPatente().equalsIgnoreCase(patente)));
    }

    public List<Cliente> getClientes() {
        return clienteList;
    }
    
    String rutaArchivo = "clientes.txt";

     public  void exportarClientesAlCerrar() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(rutaArchivo))) {
            writer.write("Legajo;Nombre;Apellido;Tipo;Descuento;Saldo");
            writer.newLine();

            for (Cliente c : clienteList) {
                String linea = c.getLegajo() + ";" +
                               c.getNombre() + ";" +
                               c.getApellido() + ";" +
                               c.getTipoCliente().getNombre() + ";" +
                               (100 - c.getTipoCliente().getDescuento() * 100) + "%" + ";" +
                               c.getCuenta().getSaldo();
                writer.write(linea);
                writer.newLine();
            }

        } catch (IOException ex) {
            System.err.println("Error al guardar clientes: " + ex.getMessage());
        }

    }

    public void importarDesdeArchivo(String ruta) {
        try (BufferedReader reader = new BufferedReader(new FileReader(ruta))) {
            String linea;
            boolean primera = true;

            while ((linea = reader.readLine()) != null) {
                if (primera) { // salta encabezado
                    primera = false;
                    continue;
                }

                String[] partes = linea.split(";");
                if (partes.length != 6) continue;

                int legajo = Integer.parseInt(partes[0]);
                String nombre = partes[1];
                String apellido = partes[2];
                String tipoNombre = partes[3];
                double descuento = 1 - (Double.parseDouble(partes[4].replace("%", "")) / 100);
                double saldo = Double.parseDouble(partes[5]);

                TipoCliente tipo = new TipoCliente(tipoNombre, descuento);
                CuentaCorriente cuenta = new CuentaCorriente(saldo);
                Cliente cliente = new Cliente(nombre, apellido, legajo, tipo);

                cliente.getCuenta().setSaldo(saldo);

                clienteList.add(cliente);
            }

        } catch (IOException e) {
            System.err.println("Error al leer clientes: " + e.getMessage());
        }
    }


    public void importarVehiculosDesdeArchivo(String ruta) {
        try (BufferedReader reader = new BufferedReader(new FileReader(ruta))) {
            String linea;
            boolean primera = true;
    
            while ((linea = reader.readLine()) != null) {
                if (primera) {
                    primera = false;
                    continue;
                }
    
                String[] partes = linea.split(";");
                if (partes.length != 6) continue;
    
                String patente = partes[0];
                String modelo = partes[1];
                String marca = partes[2];
                int año = Integer.parseInt(partes[3]);
                String color = partes[4];
                int legajoDueño = Integer.parseInt(partes[5]);
    
                Cliente cliente = buscarPorLegajo(legajoDueño);
                if (cliente != null) {
                    cliente.getCuenta().agregarVehiculo(patente, modelo, marca, año, color, legajoDueño);
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer vehículos: " + e.getMessage());
        }
    }


    public void exportarVehiculosAlCerrar() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("vehiculos.txt"))) {
            writer.write("Patente;Modelo;Marca;Año;Color;LegajoDueño");
            writer.newLine();
    
            for (Cliente c : clienteList) {
                for (Vehiculo v : c.getCuenta().getVehiculo()) {
                    String linea = v.getPatente() + ";" +
                                   v.getModelo() + ";" +
                                   v.getMarca() + ";" +
                                   v.getAño() + ";" +
                                   v.getColor() + ";" +
                                   v.getDueño();
                    writer.write(linea);
                    writer.newLine();
                }
            }
    
        } catch (IOException ex) {
            System.err.println("Error al guardar vehículos: " + ex.getMessage());
        }
    }


public boolean eliminarCliente(int legajo) {
    Cliente cliente = buscarPorLegajo(legajo);
    if (cliente != null) {
        clienteList.remove(cliente);
        return true;
    }
    return false;
}


public boolean modificarCliente(int legajo, String nuevoNombre, String nuevoApellido, TipoCliente nuevoTipo) {
    Cliente cliente = buscarPorLegajo(legajo);
    if (cliente != null) {
        cliente.setNombre(nuevoNombre);
        cliente.setApellido(nuevoApellido);
        cliente.setTipoCliente(nuevoTipo);
        return true;
    }
    return false;
}


public boolean eliminarVehiculo(String patente) {
    Cliente cliente = buscarPorPatente(patente);
    if (cliente != null) {
        return cliente.getCuenta().getVehiculo().removeIf(v -> v.getPatente().equalsIgnoreCase(patente));
    }
    return false;
}


public boolean modificarVehiculo(String patente, String nuevoModelo, String nuevaMarca, int nuevoAño, String nuevoColor) {
    Cliente cliente = buscarPorPatente(patente);
    if (cliente != null) {
        for (Vehiculo v : cliente.getCuenta().getVehiculo()) {
            if (v.getPatente().equalsIgnoreCase(patente)) {
                v.setModelo(nuevoModelo);
                v.setMarca(nuevaMarca);
                v.setAño(nuevoAño);
                v.setColor(nuevoColor);
                return true;
            }
        }
    }
    return false;
}
public void exportarRecargasAlCerrar() {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter("recargas.txt"))) {
        writer.write("NroOperacion;Fecha;Monto;Legajo;Nombre;Apellido");
        writer.newLine();

        for (Recarga r : recargaList) {
            String linea = r.getNroOperacion() + ";" +
                           r.getFechaRecarga() + ";" +
                           r.getMonto() + ";" +
                           r.getCliente().getLegajo() + ";" +
                           r.getCliente().getNombre() + ";" +
                           r.getCliente().getApellido();
            writer.write(linea);
            writer.newLine();
        }

    } catch (IOException ex) {
        System.err.println("Error al guardar recargas: " + ex.getMessage());
    }
}

public void importarRecargasDesdeArchivo(String ruta) {
    recargaList.clear();    
    try (BufferedReader reader = new BufferedReader(new FileReader(ruta))) {
        String linea;
        boolean primera = true;

        while ((linea = reader.readLine()) != null) {
            if (primera) {
                primera = false;
                continue;
            }

            String[] partes = linea.split(";");
            if (partes.length != 6) continue;

            int nroOperacion = Integer.parseInt(partes[0]);
            LocalDateTime fecha = LocalDateTime.parse(partes[1]);
            double monto = Double.parseDouble(partes[2]);
            int legajo = Integer.parseInt(partes[3]);

            Cliente cliente = buscarPorLegajo(legajo);
            if (cliente != null) {
                Recarga recarga = new Recarga(nroOperacion, fecha, monto, cliente);
                recargaList.add(recarga);
            }
        }

    } catch (IOException e) {
        System.err.println("Error al leer recargas: " + e.getMessage());
    }
}


}
