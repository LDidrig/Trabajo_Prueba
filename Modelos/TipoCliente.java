package Modelos;

public class TipoCliente {
    private String nombre;
    private double descuento;

    public TipoCliente(String nombre, double descuento) {
        this.nombre = nombre;
        this.descuento = descuento;
    }

    public double getDescuento(){
        return descuento;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }

}
