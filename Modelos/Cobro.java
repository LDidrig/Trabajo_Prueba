package Modelos;
import java.time.LocalDateTime;

public class Cobro {
    private static int nroOperacionGlobal = 0;

    private int nroOperacion;
    private LocalDateTime fechaCobro;
    private Double tarifa;
    private MetodoPago metodoPago;

    public Cobro(int numero, LocalDateTime fechaCobro, Double tarifa, MetodoPago metodoPago) {
        this.nroOperacion = numero;
        this.fechaCobro = fechaCobro;
        this.tarifa = tarifa;
        this.metodoPago = metodoPago;
    }

    public static int gentNroOperacionGlobal(){
        nroOperacionGlobal ++;
        return nroOperacionGlobal;
    }

    public double getTarifa(){
        return tarifa;
    }

    public MetodoPago getMetodoPago() {
        return metodoPago;
    }

    public int getNroOperacion(){
        return nroOperacion;
    }




}
