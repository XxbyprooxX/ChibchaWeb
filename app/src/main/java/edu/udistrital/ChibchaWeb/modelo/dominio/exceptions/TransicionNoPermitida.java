package edu.udistrital.ChibchaWeb.modelo.dominio.exceptions;

/**
 * El estado actual del ticket no permite la operación (comportamiento por defecto de la clase State, modelo v15).
 *
 * @trace dominio:EstadoTicket CU-TCK-004 CU-TCK-005
 */
public class TransicionNoPermitida extends RuntimeException {
    public TransicionNoPermitida(String mensaje) {
        super(mensaje);
    }
}
