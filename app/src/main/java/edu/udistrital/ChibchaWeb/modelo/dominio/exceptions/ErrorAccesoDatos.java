package edu.udistrital.ChibchaWeb.modelo.dominio.exceptions;

/**
 * La base de datos no respondió (evento "Error al conectar a la base de datos" de los diagramas de actividades).
 * La lanzan las implementaciones de los Repository; la Capa de Servicios la traduce al resultado del caso de uso.
 *
 * @trace CU-ACC-005/FE-4 DA-ACC-005
 */
public class ErrorAccesoDatos extends RuntimeException {
    public ErrorAccesoDatos(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }

    public ErrorAccesoDatos(String mensaje) {
        super(mensaje);
    }
}
