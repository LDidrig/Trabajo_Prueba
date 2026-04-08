package Gestores;

import Modelos.*;
import java.io.*;
import java.util.*;

public class GestorUsuarios {
    private List<Usuario> usuarios;
    private RolUsuario rolUsuario;

    public GestorUsuarios(String rutaArchivo) {
        usuarios = new ArrayList<>();
        cargarDesdeArchivo(rutaArchivo);
    }

    private void cargarDesdeArchivo(String ruta) {
        try (BufferedReader reader = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] partes = linea.split(";");
                if (partes.length != 3) continue;

                String nombre = partes[0];
                String clave = partes[1];
                RolUsuario rol = rolUsuario.valueOf(partes[2].toUpperCase());

                usuarios.add(new Usuario(nombre, clave, rol));
            }
        } catch (IOException e) {
            System.err.println("Error al leer usuarios: " + e.getMessage());
        }
    }

    public Usuario validarLogin(String nombre, String clave) {
        for (Usuario u : usuarios) {
            if (u.getNombreUsuario().equals(nombre) && u.getContraseña().equals(clave)) {
                return u;
            }
        }
        return null;
    }

}