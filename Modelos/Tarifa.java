package Modelos;

public class Tarifa {
    private double tarifaBase;
 
    public Tarifa(Double tarifa){
        this.tarifaBase = tarifa;
    }

    public double getTarifaBase(){
        return tarifaBase;
    }
}
