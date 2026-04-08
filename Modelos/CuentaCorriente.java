package Modelos;
import java.util.ArrayList;
import java.util.List;


public class CuentaCorriente {
    private double saldo;
    private List<Vehiculo> vehiculo;


    public void agregarVehiculo(String patente, String modelo, String marca, int año, String color, int legajo){
        this.vehiculo.add(new Vehiculo(patente, modelo, marca, año, color, legajo));
    }

    public CuentaCorriente(double saldo) {
        this.saldo = saldo;
        this.vehiculo = new ArrayList<>();
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo){
        this.saldo = saldo;
    }

    public List<Vehiculo> getVehiculo() {
        return vehiculo;
    }
}
