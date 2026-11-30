package edu.udistrital.ChibchaWeb.presentation.vistas.soporte;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Ticket;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Formatos;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.componentes.Insignia;
import edu.udistrital.ChibchaWeb.presentation.componentes.ModeloTabla;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelDetalle;

/** Utilidades compartidas por las vistas de tickets. */
final class DetalleTicket {
    private DetalleTicket() {
    }

    static ModeloTabla<Ticket> modelo() {
        return new ModeloTabla<Ticket>()
                .columna("ID", Ticket::getCodigo)
                .columna("Título", Ticket::getTitulo)
                .columna("Cliente", t -> t.getReportante().getNombreCompleto())
                .columna("Creado", t -> Formatos.fechaHora(t.getFechaCreacion()))
                .columna("Nivel", t -> new Insignia(t.getNivelActual().getNombre(), Insignia.Tono.INFO))
                .columna("Estado", t -> new Insignia(t.getEstado().getEtiqueta(), Insignia.tonoPara(t.getEstado().getEtiqueta())));
    }

    static void llenar(PanelDetalle p, Ticket t) {
        p.limpiar()
                .seccion("Ticket " + t.getCodigo())
                .datoAncho("Título", Componentes.parrafo("<b style='color:#1C2533'>" + t.getTitulo() + "</b>", 360))
                .dato("Estado", new Insignia(t.getEstado().getEtiqueta(), Insignia.tonoPara(t.getEstado().getEtiqueta())))
                .dato("Nivel de enrutamiento", new Insignia(t.getNivelActual().getNombre(), Insignia.Tono.INFO))
                .datoAncho("Sitio web", Componentes.parrafo(t.getSitioWeb().toString(), 360))
                .dato("Fecha del incidente", Formatos.fechaHora(t.getFechaIncidente()))
                .dato("Fecha de creación", Formatos.fechaHora(t.getFechaCreacion()))
                .dato("Usuario", t.getUsuarioSesion())
                .dato("Correo", t.getCorreoSesion())
                .seccion("Descripción")
                .datoAncho("Acciones realizadas", Componentes.parrafo(t.getDetalleAcciones().replace("\n", "<br>"), 360))
                .datoAncho("Comportamiento anómalo", Componentes.parrafo(t.getComportamientoAnomalo(), 360))
                .seccion("Resolución")
                .datoAncho("Solución", Componentes.parrafo(t.getSolucion().isBlank() ? "Pendiente" : t.getSolucion(), 360))
                .dato("Atendido por", t.getAtendidoPor() == null ? "—" : t.getAtendidoPor().getNombreCompleto())
                .dato("Fecha de resolución", Formatos.fechaHora(t.getFechaResolucion()))
                .terminar();
    }
}
