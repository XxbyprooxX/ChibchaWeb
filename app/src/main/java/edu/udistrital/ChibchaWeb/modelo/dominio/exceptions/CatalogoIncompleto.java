package edu.udistrital.ChibchaWeb.modelo.dominio.exceptions;

/**
 * Falta un valor de catálogo que el modelo exige (p. ej. no hay categorías de distribuidor activas para asignar la
 * inicial). Es un problema de configuración de los datos, no un flujo del caso de uso.
 *
 * @trace dominio:CatalogoBase
 */
public class CatalogoIncompleto extends RuntimeException {
    public CatalogoIncompleto(String mensaje) {
        super(mensaje);
    }
}
