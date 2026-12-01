package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.TransicionNoPermitida;

/**
 * Estado concreto inicial: el ticket espera atención en su nivel actual (State: ConcreteState).
 *
 * @trace dominio:EstadoPendiente CU-TCK-002 CU-TCK-004 CU-TCK-005
 */
public class EstadoPendiente extends EstadoTicket {
    static final String MENSAJE_MISMO_NIVEL = "El ticket ya está en ese nivel de soporte.";
    static final String MENSAJE_OTRO_NIVEL = "Solo un técnico del nivel del ticket puede atenderlo.";

    EstadoPendiente(Ticket contexto) {
        super(PENDIENTE, contexto);
    }

    /** Pendiente → Pendiente en cualquier otro nivel (sube o baja); rechaza el mismo nivel. */
    @Override
    public void cambiarNivel(NivelSoporte nivelDestino) {
        if (nivelDestino.esLaMismaQue(contexto().nivelActual()) || nivelDestino.numero() == contexto().nivelActual().numero()) {
            throw new TransicionNoPermitida(MENSAJE_MISMO_NIVEL);
        }
        contexto().fijarNivel(nivelDestino);
    }

    /** Pendiente → En atención, si el empleado atiende el nivel actual. */
    @Override
    public void tomar(Empleado empleado) {
        boolean atiendeElNivel = empleado.nivelSoporte().map(n -> n.numero() == contexto().nivelActual().numero())
                .orElse(false);
        if (!atiendeElNivel) {
            throw new TransicionNoPermitida(MENSAJE_OTRO_NIVEL);
        }
        contexto().asignar(empleado);
        contexto().cambiarEstado(new EstadoEnAtencion(contexto()));
    }

    @Override
    public boolean permiteModificacion() {
        return true;
    }
}
