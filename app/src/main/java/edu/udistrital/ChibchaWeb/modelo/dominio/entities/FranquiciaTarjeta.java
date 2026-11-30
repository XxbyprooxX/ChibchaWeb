package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.util.List;

/**
 * Franquicia de tarjeta (VISA, MASTERCARD, DINERS; RF-16). Las longitudes y prefijos son datos del catálogo.
 *
 * @trace dominio:FranquiciaTarjeta
 */
public class FranquiciaTarjeta extends CatalogoBase {
    private final List<Integer> longitudesNumero;
    private final int longitudCodigoSeguridad;
    private final List<String> prefijos;

    public FranquiciaTarjeta(Long id, String codigo, String nombre, List<Integer> longitudesNumero,
                             int longitudCodigoSeguridad, List<String> prefijos) {
        super(id, codigo, nombre);
        this.longitudesNumero = List.copyOf(longitudesNumero);
        this.longitudCodigoSeguridad = longitudCodigoSeguridad;
        this.prefijos = List.copyOf(prefijos);
    }

    public boolean admiteLongitud(int longitud) {
        return longitudesNumero.contains(longitud);
    }

    public boolean admitePrefijo(String numero) {
        return numero != null && prefijos.stream().anyMatch(numero::startsWith);
    }

    public boolean admiteLongitudCodigo(int longitud) {
        return longitud == longitudCodigoSeguridad;
    }

    public int longitudCodigoSeguridad() {
        return longitudCodigoSeguridad;
    }
}
