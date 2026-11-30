package edu.udistrital.ChibchaWeb.presentation.vistas.dominios;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.SolicitudDominio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Formatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioDominios;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Sesion;
import edu.udistrital.ChibchaWeb.presentation.componentes.Boton;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.componentes.Insignia;
import edu.udistrital.ChibchaWeb.presentation.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.presentation.componentes.ModeloTabla;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Vista;

import javax.swing.JTable;
import java.awt.BorderLayout;

/** Historial de solicitudes de registro y transferencia de dominio del cliente. */
public class SolicitudesDominioPanel extends Vista {
    private final PuertoSolicitudesDominio servicio;
    private final ModeloTabla<SolicitudDominio> modelo = new ModeloTabla<SolicitudDominio>()
            .columna("Código", s -> "DOM-" + s.getId())
            .columna("Tipo", s -> s.getTipo().getEtiqueta())
            .columna("Fecha", s -> Formatos.fechaHora(s.getFechaSolicitud()))
            .columna("Dominios", SolicitudDominio::getResumenUrls)
            .columna("Estado", s -> new Insignia(s.getEstado().getEtiqueta(), Insignia.tonoPara(s.getEstado().getEtiqueta())))
            .columna("Observación", SolicitudDominio::getObservacion);
    private final JTable tabla = Componentes.tabla(modelo);

    public SolicitudesDominioPanel(Navegador nav) {
        super(nav, "Mis solicitudes de dominio", "Seguimiento de las solicitudes enviadas al registrador externo.",
                Rutas.DOMINIOS);
        this.servicio = nav.servicios().solicitudesDominio();
        PanelTarjeta tarjeta = new PanelTarjeta(new BorderLayout(0, 12));
        tarjeta.add(Componentes.envolverTabla(tabla), BorderLayout.CENTER);
        tarjeta.add(Componentes.barraAcciones(new Boton("Ver archivo XML", Boton.Variante.PRIMARIO, e -> verXml())),
                BorderLayout.SOUTH);
        getContenido().add(tarjeta, BorderLayout.CENTER);
    }

    @Override
    public void alMostrar() {
        try {
            modelo.setDatos(servicio.solicitudesDe((Cliente) Sesion.persona()));
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
        }
    }

    private void verXml() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            Mensajes.advertencia(this, "Sin selección", "Seleccione una solicitud de la lista.");
            return;
        }
        new XmlSolicitudDialog(this, modelo.getFila(tabla.convertRowIndexToModel(fila))).setVisible(true);
    }
}
