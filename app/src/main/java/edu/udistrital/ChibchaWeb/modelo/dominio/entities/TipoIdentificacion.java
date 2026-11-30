package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.util.regex.Pattern;

/**
 * Tipo de documento (CC, NIT, CE…). Sus reglas de formato son datos del catálogo.
 *
 * @trace dominio:TipoIdentificacion
 */
public class TipoIdentificacion extends CatalogoBase {
    private final Pattern patronFormato;
    private final int longitudMinima;
    private final int longitudMaxima;

    public TipoIdentificacion(Long id, String codigo, String nombre, String patronFormato,
                              int longitudMinima, int longitudMaxima) {
        super(id, codigo, nombre);
        this.patronFormato = Pattern.compile(patronFormato);
        this.longitudMinima = longitudMinima;
        this.longitudMaxima = longitudMaxima;
    }

    /** Aplica longitud y patrón al valor recibido. */
    public boolean validarFormato(String valor) {
        if (valor == null) {
            return false;
        }
        String v = valor.trim();
        return v.length() >= longitudMinima && v.length() <= longitudMaxima && patronFormato.matcher(v).matches();
    }

    /** Texto del formato esperado, para el mensaje de ACC-005: "Cédula de ciudadanía (6 a 10 caracteres)". */
    public String describirFormato() {
        return nombre() + " (" + longitudMinima + " a " + longitudMaxima + " caracteres)";
    }
}
