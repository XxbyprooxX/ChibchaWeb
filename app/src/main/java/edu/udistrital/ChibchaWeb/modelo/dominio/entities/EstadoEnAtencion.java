package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.time.LocalDateTime;

/**
 * Estado concreto: un técnico tomó el ticket y lo atiende en el nivel actual (State: ConcreteState).
 *
 * @trace dominio:EstadoEnAtencion CU-TCK-004 CU-TCK-005
 */
public class EstadoEnAtencion extends EstadoTicket {
    EstadoEnAtencion(Ticket contexto) {
        super(EN_ATENCION, contexto);
    }

    /** En atención → Resuelto: guarda la solución y la fecha de resolución. */
    @Override
    public void registrarSolucion(String solucion, LocalDateTime momento) {
        contexto().fijarResultado(solucion, momento);
        contexto().cambiarEstado(new EstadoResuelto(contexto()));
    }

    /** En atención → No resuelto: guarda lo intentado. */
    @Override
    public void registrarNoResuelto(String descripcion, LocalDateTime momento) {
        contexto().fijarResultado(descripcion, momento);
        contexto().cambiarEstado(new EstadoNoResuelto(contexto()));
    }

    /** En atención → Pendiente en otro nivel, sin técnico asignado. */
    @Override
    public void cambiarNivel(NivelSoporte nivelDestino) {
        EstadoPendiente pendiente = new EstadoPendiente(contexto());
        pendiente.cambiarNivel(nivelDestino);
        contexto().liberar();
        contexto().cambiarEstado(pendiente);
    }

    @Override
    public boolean permiteModificacion() {
        return true;
    }
}
