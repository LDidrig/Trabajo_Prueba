package Modelos;

import java.time.LocalDateTime;

public class Recarga {
    private static int nroRecargaGlobal = 0;
    private int nroOperacion;
    private LocalDateTime fechaRecarga;
    private double monto;
    private Cliente cliente;

    // Constructor para nuevas recargas
    public Recarga(Cliente cliente, double monto) {
        this.nroOperacion = ++nroRecargaGlobal;
        this.fechaRecarga = LocalDateTime.now();
        this.monto = monto;
        this.cliente = cliente;
    }

    // Constructor para importar recargas
    public Recarga(int nroOperacion, LocalDateTime fechaRecarga, double monto, Cliente cliente) {
        this.nroOperacion = nroOperacion;
        this.fechaRecarga = fechaRecarga;
        this.monto = monto;
        this.cliente = cliente;
        if (nroOperacion > nroRecargaGlobal) {
            nroRecargaGlobal = nroOperacion;
        }
    }

    public int getNroOperacion() {
        return nroOperacion;
    }

    public LocalDateTime getFechaRecarga() {
        return fechaRecarga;
    }

    public double getMonto() {
        return monto;
    }

    public Cliente getCliente() {
        return cliente;
    }
}