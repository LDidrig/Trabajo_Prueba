package Modelos;

public class Plaza {
    private int numeroPlaza;
    private String estado;

    public Plaza(int numero, String nombre){
        this.numeroPlaza = numero;
        this.estado = nombre;
    }
    public int getNumeroPlaza(){
        return numeroPlaza;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado){
        this.estado = estado;
    }

    @Override
    public String toString() {
        return numeroPlaza + " - " + estado;
    }
}
