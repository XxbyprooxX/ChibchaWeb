package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

/**
 * Estado concreto: el nivel actual no pudo resolver; se puede volver a tomar o cambiar de nivel (State: ConcreteState).
 *
 * @trace dominio:EstadoNoResuelto CU-TCK-004 CU-TCK-005
 */
public class EstadoNoResuelto extends EstadoTicket {
    EstadoNoResuelto(Ticket contexto) {
        super(NO_RESUELTO, contexto);
    }

    /** No resuelto → Pendiente en otro nivel (superior o inferior). */
    @Override
    public void cambiarNivel(NivelSoporte nivelDestino) {
        EstadoPendiente pendiente = new EstadoPendiente(contexto());
        pendiente.cambiarNivel(nivelDestino);
        contexto().liberar();
        contexto().cambiarEstado(pendiente);
    }

    /** No resuelto → En atención: otro intento en el mismo nivel. */
    @Override
    public void tomar(Empleado empleado) {
        new EstadoPendiente(contexto()).tomar(empleado);
    }

    @Override
    public boolean permiteModificacion() {
        return true;
    }
}
