package Gestores;

import Modelos.Plaza;
import java.util.ArrayList;
import java.util.List;

public class GestionarEstacionamiento {
    private List<Plaza> plazas;

    public GestionarEstacionamiento(int cantidadPlazas) {
        plazas = new ArrayList<>();
        for (int i = 1; i <= cantidadPlazas; i++) {
            plazas.add(new Plaza(i, "Libre"));
        }
    }

    public List<Plaza> getPlazas() {
        return plazas;
    }

    public Plaza buscarPlazaPorNumero(int numero) {
        return plazas.stream()
                .filter(p -> p.getNumeroPlaza() == numero)
                .findFirst()
                .orElse(null);
    }
}