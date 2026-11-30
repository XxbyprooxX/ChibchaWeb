package edu.udistrital.ChibchaWeb.vista.vistas.soporte;

import edu.udistrital.ChibchaWeb.controlador.puertos.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Ticket;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioSoporte;
import edu.udistrital.ChibchaWeb.vista.componentes.Boton;
import edu.udistrital.ChibchaWeb.vista.componentes.Componentes;
import edu.udistrital.ChibchaWeb.vista.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.vista.componentes.ModeloTabla;
import edu.udistrital.ChibchaWeb.vista.componentes.PanelDetalle;
import edu.udistrital.ChibchaWeb.vista.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.vista.componentes.PanelVacio;
import edu.udistrital.ChibchaWeb.vista.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.vista.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.vista.navegacion.Vista;

import javax.swing.JPanel;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import java.awt.BorderLayout;
import java.awt.CardLayout;

/** Seguimiento de los tickets generados por el cliente autenticado. */
public class MisTicketsPanel extends Vista {
    private final PuertoConsultarTickets servicio;
    private final ModeloTabla<Ticket> modelo = DetalleTicket.modelo();
    private final JTable tabla = Componentes.tabla(modelo);
    private final PanelDetalle detalle = new PanelDetalle(2);
    private final CardLayout tarjetas = new CardLayout();
    private final JPanel derecha = new JPanel(tarjetas);

    public MisTicketsPanel(Navegador nav) {
        super(nav, "Mis tickets", "Estado, nivel de servicio y solución de los tickets que ha reportado.", Rutas.SOPORTE);
        this.servicio = nav.servicios().consultarTickets();
        getEncabezado().agregarAccion(new Boton("Generar ticket", Boton.Variante.PRIMARIO, e -> nav.ir(Rutas.TCK_GENERAR)));
        PanelTarjeta lista = new PanelTarjeta(new BorderLayout());
        lista.add(Componentes.envolverTabla(tabla), BorderLayout.CENTER);
        PanelTarjeta panelDetalle = new PanelTarjeta(new BorderLayout());
        panelDetalle.add(Componentes.desplazable(detalle), BorderLayout.CENTER);
        PanelTarjeta vacio = new PanelTarjeta(new BorderLayout());
        vacio.add(new PanelVacio("TK", "Seleccione un ticket", "El detalle del ticket aparecerá aquí."));
        derecha.setOpaque(false);
        derecha.add(vacio, "vacio");
        derecha.add(panelDetalle, "detalle");
        JSplitPane split = Componentes.dividir(lista, derecha, 0.55);
        getContenido().add(split, BorderLayout.CENTER);
        tabla.getSelectionModel().addListSelectionListener(e -> {
            int f = tabla.getSelectedRow();
            if (!e.getValueIsAdjusting() && f >= 0) {
                DetalleTicket.llenar(detalle, modelo.getFila(tabla.convertRowIndexToModel(f)));
                tarjetas.show(derecha, "detalle");
            }
        });
    }

    @Override
    public void alMostrar() {
        try {
            modelo.setDatos(servicio.buscar(new ServicioSoporte.FiltroTickets()));
            tarjetas.show(derecha, "vacio");
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
        }
    }
}
