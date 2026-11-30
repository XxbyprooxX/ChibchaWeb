package edu.udistrital.ChibchaWeb.presentation.vistas.clientes;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.EstadoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.SolicitudEliminacion;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Formatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioPerfiles;
import edu.udistrital.ChibchaWeb.presentation.componentes.Boton;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.componentes.Insignia;
import edu.udistrital.ChibchaWeb.presentation.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.presentation.componentes.ModeloTabla;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelDetalle;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelVacio;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Vista;

import javax.swing.JPanel;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.FlowLayout;

/**
 * CLI-003 Eliminar Perfil Cliente (Administrador): lista de solicitudes de eliminación con opción
 * Seleccionar y detalle de la solicitud y del cliente con opciones Eliminar y Cancelar.
 */
public class SolicitudesEliminacionPanel extends Vista {
    private final PuertoEliminarPerfilCliente servicio;
    private final ModeloTabla<SolicitudEliminacion> modelo = new ModeloTabla<SolicitudEliminacion>()
            .columna("Solicitud", s -> "SOL-" + s.getId())
            .columna("Cliente", s -> s.getSolicitante().getNombreCompleto())
            .columna("Fecha", s -> Formatos.fechaHora(s.getFechaSolicitud()))
            .columna("Estado", s -> new Insignia(s.getEstado().getEtiqueta(), Insignia.tonoPara(s.getEstado().getEtiqueta())));
    private final JTable tabla = Componentes.tabla(modelo);
    private final CardLayout tarjetas = new CardLayout();
    private final JPanel derecha = new JPanel(tarjetas);
    private final PanelDetalle detalle = new PanelDetalle(2);
    private final Boton eliminar = new Boton("Eliminar", Boton.Variante.PELIGRO, e -> eliminar());
    private final Boton cancelar = new Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> cancelar());
    private SolicitudEliminacion seleccionada;

    public SolicitudesEliminacionPanel(Navegador nav) {
        super(nav, "Solicitudes de Eliminación", "CLI-003 · Atienda las solicitudes enviadas por los clientes.",
                Rutas.CLIENTES);
        this.servicio = nav.servicios().eliminarPerfilCliente();
        PanelTarjeta lista = new PanelTarjeta(new BorderLayout(0, 12));
        lista.add(Componentes.cabeceraSeccion("Solicitudes recibidas", "Seleccione una solicitud para ver el detalle", null),
                BorderLayout.NORTH);
        lista.add(Componentes.envolverTabla(tabla), BorderLayout.CENTER);
        lista.add(Componentes.filaBotones(FlowLayout.RIGHT,
                new Boton("Seleccionar", Boton.Variante.PRIMARIO, e -> seleccionar())), BorderLayout.SOUTH);
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) seleccionar();
        });

        PanelTarjeta panelDetalle = new PanelTarjeta(new BorderLayout(0, 12));
        panelDetalle.add(Componentes.cabeceraSeccion("Detalle de la solicitud", null, null), BorderLayout.NORTH);
        panelDetalle.add(Componentes.desplazable(detalle), BorderLayout.CENTER);
        panelDetalle.add(Componentes.filaBotones(FlowLayout.RIGHT, cancelar, eliminar), BorderLayout.SOUTH);
        PanelTarjeta vacio = new PanelTarjeta(new BorderLayout());
        vacio.add(new PanelVacio("SE", "Sin selección", "Seleccione una solicitud de la lista para revisar los datos del cliente."));
        derecha.setOpaque(false);
        derecha.add(vacio, "vacio");
        derecha.add(panelDetalle, "detalle");

        JSplitPane split = Componentes.dividir(lista, derecha, 0.55);
        getContenido().add(split, BorderLayout.CENTER);
    }

    @Override
    public void alMostrar() {
        try {
            modelo.setDatos(servicio.solicitudesEliminacion());
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
        }
        seleccionada = null;
        tarjetas.show(derecha, "vacio");
    }

    private void seleccionar() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) return;
        seleccionada = modelo.getFila(tabla.convertRowIndexToModel(fila));
        Cliente c = seleccionada.getSolicitante();
        detalle.limpiar()
                .seccion("Solicitud")
                .dato("Código", "SOL-" + seleccionada.getId())
                .dato("Estado", new Insignia(seleccionada.getEstado().getEtiqueta(),
                        Insignia.tonoPara(seleccionada.getEstado().getEtiqueta())))
                .dato("Fecha de solicitud", Formatos.fechaHora(seleccionada.getFechaSolicitud()))
                .dato("Fecha de atención", Formatos.fechaHora(seleccionada.getFechaAtencion()))
                .datoAncho("Motivo", Componentes.parrafo(seleccionada.getMotivo(), 380))
                .seccion("Datos del cliente")
                .dato("Nombre", c.getNombreCompleto())
                .dato("Identificación", c.getTipoIdentificacion().getCodigo() + " " + c.getIdentificacion())
                .dato("Usuario", c.getNombreUsuario())
                .dato("Correo", c.getCorreo())
                .dato("Teléfono", c.getTelefono())
                .datoAncho("Dirección", Componentes.parrafo(c.getDireccion().toString(), 380))
                .dato("Paquete", c.getPlan() == null ? "—" : c.getPlan().getNombre())
                .dato("Sitios web", String.valueOf(c.getSitiosWeb().size()))
                .terminar();
        boolean pendiente = seleccionada.getEstado() == EstadoSolicitudEliminacion.PENDIENTE;
        eliminar.setEnabled(pendiente);
        cancelar.setEnabled(pendiente);
        tarjetas.show(derecha, "detalle");
    }

    private void cancelar() {
        Mensajes.info(this, "Operación cancelada", "El perfil del cliente no fue eliminado.");
        tabla.clearSelection();
        tarjetas.show(derecha, "vacio");
    }

    private void eliminar() {
        if (seleccionada == null) return;
        try {
            servicio.atenderEliminacion(seleccionada);
            Mensajes.exito(this, "Eliminación exitosa", "El perfil de " + seleccionada.getSolicitante().getNombreCompleto()
                    + " fue eliminado del sistema.");
            volver();
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
        }
    }
}
