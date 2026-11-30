package edu.udistrital.ChibchaWeb.presentation.vistas.comun;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Persona;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.componentes.Boton;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelDetalle;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import java.awt.BorderLayout;

/**
 * Flujo de eliminación (EMP-004 / DIST-004): seleccionar → información con opciones
 * Eliminar perfil y Cancelar → eliminación → mensaje de eliminación exitosa.
 */
public abstract class VistaEliminarPerfil<T extends Persona> extends VistaSeleccionDetalle<T> {
    private static final String PANEL_DETALLE = "detalle";
    private final PanelDetalle detalle = new PanelDetalle(2);

    protected VistaEliminarPerfil(Navegador nav, String titulo, String descripcion, String rutaPadre,
                                  String tituloLista, String sigla) {
        super(nav, titulo, descripcion, rutaPadre, tituloLista, sigla,
                "Seleccione el registro que desea eliminar para revisar su información.");
        PanelTarjeta panel = new PanelTarjeta(new BorderLayout(0, 12));
        PanelTarjeta aviso = new PanelTarjeta(new BorderLayout()).conColores(Tema.ERROR_SUAVE, new java.awt.Color(0xF5C2BD));
        aviso.conRelleno(10, 14);
        aviso.add(Componentes.parrafo("<b style='color:#B42318'>Atención:</b> se eliminarán el perfil y las credenciales "
                + "de acceso. Esta acción no se puede deshacer.", 360), BorderLayout.CENTER);
        javax.swing.JPanel norte = new javax.swing.JPanel(new BorderLayout(0, 10));
        norte.setOpaque(false);
        norte.add(Componentes.cabeceraSeccion("Información del perfil", null, null), BorderLayout.NORTH);
        norte.add(aviso, BorderLayout.CENTER);
        panel.add(norte, BorderLayout.NORTH);
        panel.add(Componentes.desplazable(detalle), BorderLayout.CENTER);
        panel.add(Componentes.barraAcciones(
                new Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> reiniciar()),
                new Boton("Eliminar perfil", Boton.Variante.PELIGRO, e -> eliminar())), BorderLayout.SOUTH);
        agregarPanel(PANEL_DETALLE, panel);
    }

    protected abstract void eliminar(T persona) throws ExcepcionBaseDatos, ExcepcionNegocio;

    @Override
    protected void mostrarSeleccion(T persona) {
        detalle.limpiar();
        DetallesPersona.detallados(detalle, persona);
        detalle.terminar();
        mostrarPanel(PANEL_DETALLE);
    }

    private void eliminar() {
        if (seleccionado == null) return;
        if (!Mensajes.confirmar(this, "Confirmar eliminación", "¿Eliminar definitivamente el perfil de "
                + seleccionado.getNombreCompleto() + "?", "Eliminar perfil", "Cancelar")) {
            return;
        }
        try {
            eliminar(seleccionado);
            Mensajes.exito(this, "Eliminación exitosa", "El perfil de " + seleccionado.getNombreCompleto()
                    + " fue eliminado.");
            volver();
        } catch (ExcepcionNegocio ex) {
            Mensajes.advertencia(this, "Operación no permitida", ex.getMessage());
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
        }
    }
}
