package edu.udistrital.ChibchaWeb.modelo.dominio.valueobjects;

/**
 * Dirección de una persona: objeto valor embebido, sin identidad propia. Se valida antes de persistir (RF-04).
 *
 * @trace dominio:Direccion
 */
public record Direccion(String linea, String ciudad, String departamento, String pais, String codigoPostal) {

    public Direccion {
        linea = texto(linea);
        ciudad = texto(ciudad);
        departamento = texto(departamento);
        pais = texto(pais);
        codigoPostal = texto(codigoPostal);
    }

    /**
     * Línea y ciudad con valor. El modelo menciona también departamento y país, pero la regla de DS-ACC-005 (la que
     * aprobó el equipo, ver discrepancias.md) exige solo dirección y ciudad.
     */
    public boolean estaCompleta() {
        return !linea.isBlank() && !ciudad.isBlank();
    }

    /**
     * El modelo dice "verifica la estructura del código postal si existe" pero no define esa estructura ni la tiene la
     * GUI (ver discrepancias.md): hasta que se defina, cualquier valor, incluso vacío, es aceptado.
     */
    public boolean validarCodigoPostal() {
        return true;
    }

    private static String texto(String valor) {
        return valor == null ? "" : valor.trim();
    }
}
