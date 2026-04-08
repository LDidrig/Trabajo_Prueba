package Modelos;

public class Cliente {
    private String nombre;
    private String apellido;
    private int legajo;
    private TipoCliente tipoCliente;
    private CuentaCorriente cuenta;

    public Cliente(String nombre, String apellido, int legajo, TipoCliente tipoCliente) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.legajo = legajo;
        this.tipoCliente = tipoCliente;
        this.cuenta = new CuentaCorriente(0);
    }

    public TipoCliente getTipoCliente(){
        return tipoCliente;
    }

    public CuentaCorriente getCuenta() {
        return cuenta;
    }

    public int getLegajo() {
        return legajo;
    }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setApellido(String apellido){
        this.apellido = apellido;
    }

    public void setTipoCliente(TipoCliente tipoCliente){
        this.tipoCliente = tipoCliente;
    }
}
