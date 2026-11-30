package edu.udistrital.ChibchaWeb.presentation.vistas.comun;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Persona;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.componentes.ModeloTabla;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelVacio;
import edu.udistrital.ChibchaWeb.presentation.componentes.SelectorPersonas;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Vista;

import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JSplitPane;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.util.List;

/**
 * Patrón maestro-detalle de los flujos "Mostrar lista de ... con opción Seleccionar" →
 * "Mostrar información de ...". A la izquierda la lista; a la derecha un CardLayout de paneles.
 */
public abstract class VistaSeleccionDetalle<T extends Persona> extends Vista {
    protected static final String PANEL_VACIO = "vacio";
    private final CardLayout tarjetas = new CardLayout();
    private final JPanel derecha = new JPanel(tarjetas);
    protected final SelectorPersonas<T> selector;
    protected T seleccionado;

    protected VistaSeleccionDetalle(Navegador nav, String titulo, String descripcion, String rutaPadre,
                                    String tituloLista, String sigla, String textoVacio) {
        super(nav, titulo, descripcion, rutaPadre);
        selector = new SelectorPersonas<>(tituloLista, columnas(), this::cargarLista, this::alSeleccionar);
        derecha.setOpaque(false);
        PanelTarjeta vacio = new PanelTarjeta(new BorderLayout());
        vacio.add(new PanelVacio(sigla, "Ningún registro seleccionado", textoVacio), BorderLayout.CENTER);
        derecha.add(vacio, PANEL_VACIO);
        JSplitPane split = Componentes.dividir(selector, derecha, 0.48);
        getContenido().add(split, BorderLayout.CENTER);
    }

    protected abstract ModeloTabla<T> columnas();

    protected abstract List<T> cargarLista();

    protected void agregarPanel(String nombre, JComponent panel) {
        derecha.add(panel, nombre);
    }

    protected void mostrarPanel(String nombre) {
        tarjetas.show(derecha, nombre);
    }

    private void alSeleccionar(T persona) {
        seleccionado = persona;
        mostrarSeleccion(persona);
    }

    /** Se invoca al pulsar Seleccionar sobre un registro. */
    protected abstract void mostrarSeleccion(T persona);

    protected void reiniciar() {
        seleccionado = null;
        selector.recargar();
        selector.getTabla().clearSelection();
        mostrarPanel(PANEL_VACIO);
    }

    @Override
    public void alMostrar() {
        reiniciar();
    }
}
