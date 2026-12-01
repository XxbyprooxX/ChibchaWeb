package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

import java.util.Objects;

/**
 * Una consulta (CONS-002…004) que no se pudo atender, con el motivo para que el controlador muestre el mensaje que
 * corresponde: el rol no tiene permiso o el alcance PROPIO no deja ver ese registro, o el evento «Error al conectar a
 * la base de datos» de los DA.
 *
 * @trace CU-CONS-002 CU-CONS-003 CU-CONS-004
 */
public class ConsultaRechazada extends RuntimeException {
    public enum Motivo { SIN_PERMISO, ERROR_CONEXION_BD }

    private final Motivo motivo;

    public ConsultaRechazada(Motivo motivo, String mensaje) {
        super(mensaje);
        this.motivo = Objects.requireNonNull(motivo, "motivo");
    }

    public Motivo motivo() {
        return motivo;
    }
}
