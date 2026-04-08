package Modelos;

import java.time.LocalDateTime;
public class IngresoEgreso {
    private LocalDateTime fechaIngreso;
    private LocalDateTime fechaEgreso;
    private Plaza plaza;
    private String patente;
    private Cobro cobro;
    private Tarifa tarifa;

    public IngresoEgreso(LocalDateTime fechaHora, Plaza plaza, String patente) {
        this.fechaIngreso = fechaHora;
        this.plaza = plaza;
        this.patente = patente;
        this.tarifa = new Tarifa(100.0);
    }

    public Tarifa getTarifa() {
        return tarifa;
    }

    public void setCobro(Cobro cobro) {
        this.cobro = cobro;
    }

    public void setFechaEgreso(LocalDateTime fechaEgreso) {
        this.fechaEgreso = fechaEgreso;
    }

    public String getPatente() {
        return patente;
    }

    public LocalDateTime getFechaEgreso() {
        return fechaEgreso;
    }

    public LocalDateTime getFechaIngreso() {
        return fechaIngreso;
    }

    public Cobro getCobro() {
        return cobro;
    }

    public Plaza getPlaza(){
        return plaza;
    }
}

