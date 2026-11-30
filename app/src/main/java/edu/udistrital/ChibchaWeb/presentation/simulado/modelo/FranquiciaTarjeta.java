package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

import java.util.Arrays;

public class FranquiciaTarjeta extends ItemCatalogo {
    private final int[] longitudesNumero;
    private final int longitudCodigoSeguridad;
    private final String[] prefijos;

    public FranquiciaTarjeta(String codigo, String nombre, int[] longitudesNumero,
                             int longitudCodigoSeguridad, String[] prefijos) {
        super(codigo, nombre, "Franquicia " + nombre);
        this.longitudesNumero = longitudesNumero;
        this.longitudCodigoSeguridad = longitudCodigoSeguridad;
        this.prefijos = prefijos;
    }

    public int[] getLongitudesNumero() {
        return longitudesNumero.clone();
    }

    public String[] getPrefijos() {
        return prefijos.clone();
    }

    public int getLongitudCodigoSeguridad() { return longitudCodigoSeguridad; }

    public boolean longitudValida(int longitud) {
        return Arrays.stream(longitudesNumero).anyMatch(l -> l == longitud);
    }

    public boolean prefijoValido(String numero) {
        return Arrays.stream(prefijos).anyMatch(numero::startsWith);
    }
}
