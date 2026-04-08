package Modelos;

public class Vehiculo {
    private int dueño;
    private String patente;
    private String modelo;
    private String marca;
    private int año;
    private String color;


    public Vehiculo(String patente, String modelo, String marca, int año, String color, int dueño){
        this.patente = patente;
        this.modelo = modelo;
        this.marca = marca;
        this.año = año;
        this.color = color;
        this.dueño = dueño;
    }

    public String getPatente(){
        return patente;
    }

    public int getDueño(){
        return dueño;
    }

    public String getMarca() {
        return marca;
    }
    
    public String getModelo() {
        return modelo;
    }
    
    public int getAño() {
        return año;
    }
    
    public String getColor() {
        return color;
    }
    

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    
    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public void setAño(int año) {
        this.año = año;
    }
    
    public void setColor(String color) {
        this.color = color;
    }

    
}
