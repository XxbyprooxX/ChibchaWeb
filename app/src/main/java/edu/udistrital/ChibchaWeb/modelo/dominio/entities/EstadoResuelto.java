package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

/**
 * Estado concreto final: el ticket se solucionó y no admite más transiciones (State: ConcreteState).
 *
 * @trace dominio:EstadoResuelto CU-TCK-005
 */
public class EstadoResuelto extends EstadoTicket {
    EstadoResuelto(Ticket contexto) {
        super(RESUELTO, contexto);
    }
}
