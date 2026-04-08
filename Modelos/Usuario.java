package Modelos;

public class Usuario {
    private String nombreUsuario;
    private String contraseña;
    private RolUsuario rol;

    public Usuario(String nombreUsuario, String contraseña, RolUsuario rol) {
        this.nombreUsuario = nombreUsuario;
        this.contraseña = contraseña;
        this.rol = rol;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public String getContraseña() {
        return contraseña;
    }

    public RolUsuario getRol() {
        return rol;
    }

    public void setClave(String nuevaClave) {
        this.contraseña = nuevaClave;
    }
    
    public void setRol(RolUsuario nuevoRol) {
        this.rol = nuevoRol;
    }

    

    @Override
    public String toString() {
        return nombreUsuario + " (" + rol + ")";
    }
}