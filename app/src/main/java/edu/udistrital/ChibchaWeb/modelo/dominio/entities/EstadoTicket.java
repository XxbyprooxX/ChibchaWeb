package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.TransicionNoPermitida;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Clase State del patrón State (Gamma et al., 1994; Kuchana p. 379): comportamiento por defecto de todos los estados
 * (la operación no está permitida) y la referencia a su contexto. Cada subclase redefine solo lo que su estado
 * permite y hace la transición. Se guarda como su código.
 *
 * @trace dominio:EstadoTicket CU-TCK-002 CU-TCK-004 CU-TCK-005
 */
public abstract class EstadoTicket {
    public static final String PENDIENTE = "PENDIENTE";
    public static final String EN_ATENCION = "EN_ATENCION";
    public static final String NO_RESUELTO = "NO_RESUELTO";
    public static final String RESUELTO = "RESUELTO";

    protected final String codigo;
    private final Ticket contexto;

    protected EstadoTicket(String codigo, Ticket contexto) {
        this.codigo = codigo;
        this.contexto = Objects.requireNonNull(contexto, "contexto");
    }

    /** InitialState (Kuchana p. 380): un ticket nuevo queda Pendiente. */
    public static EstadoTicket estadoInicial(Ticket ticket) {
        return new EstadoPendiente(ticket);
    }

    /** Reconstitución desde el código guardado (ConvertidorEstadoTicket del modelo). */
    public static EstadoTicket desdeCodigo(String codigo, Ticket ticket) {
        return switch (codigo) {
            case PENDIENTE -> new EstadoPendiente(ticket);
            case EN_ATENCION -> new EstadoEnAtencion(ticket);
            case NO_RESUELTO -> new EstadoNoResuelto(ticket);
            case RESUELTO -> new EstadoResuelto(ticket);
            default -> throw new IllegalArgumentException("Estado de ticket desconocido: " + codigo);
        };
    }

    public void cambiarNivel(NivelSoporte nivelDestino) {
        throw noPermitida("cambiar de nivel");
    }

    public void registrarSolucion(String solucion, LocalDateTime momento) {
        throw noPermitida("registrar la solución");
    }

    public void tomar(Empleado empleado) {
        throw noPermitida("tomar");
    }

    public void registrarNoResuelto(String descripcion, LocalDateTime momento) {
        throw noPermitida("registrar que no se resolvió");
    }

    public boolean permiteModificacion() {
        return false;
    }

    public String codigo() {
        return codigo;
    }

    public Ticket contexto() {
        return contexto;
    }

    protected TransicionNoPermitida noPermitida(String operacion) {
        return new TransicionNoPermitida("Un ticket en estado " + codigo + " no permite " + operacion + ".");
    }
}
