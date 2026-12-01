package edu.udistrital.ChibchaWeb.vista.vistas.comun;

import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.CodigoResultadoValidacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.DatosPerfil;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Persona;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Rol;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.vista.componentes.Boton;
import edu.udistrital.ChibchaWeb.vista.componentes.Componentes;
import edu.udistrital.ChibchaWeb.vista.componentes.FormularioPerfil;
import edu.udistrital.ChibchaWeb.vista.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.vista.componentes.PanelDetalle;
import edu.udistrital.ChibchaWeb.vista.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.vista.navegacion.Navegador;

import javax.swing.JScrollPane;
import java.awt.BorderLayout;

/**
 * Flujo de modificación (EMP-003 / DIST-003): seleccionar → información con opción Modificar →
 * formulario (Enviar / Cancelar) → ACC-005 Validar Datos → Reintentar / Salir o mensaje de éxito.
 */
public abstract class VistaModificarPerfil<T extends Persona> extends VistaSeleccionDetalle<T> {
    private static final String PANEL_DETALLE = "detalle";
    private static final String PANEL_FORMULARIO = "formulario";
    private final PanelDetalle detalle = new PanelDetalle(2);
    private final FormularioPerfil formulario;
    private final JScrollPane desplazamientoFormulario;

    protected VistaModificarPerfil(Navegador nav, String titulo, String descripcion, String rutaPadre,
                                   String tituloLista, String sigla, FormularioPerfil.Modo modo) {
        super(nav, titulo, descripcion, rutaPadre, tituloLista, sigla,
                "Seleccione un registro de la lista y pulse Seleccionar para ver su información.");
        formulario = new FormularioPerfil(modo, nav.servicios().catalogos());

        PanelTarjeta panelDetalle = new PanelTarjeta(new BorderLayout(0, 12));
        panelDetalle.add(Componentes.cabeceraSeccion("Información actual", "Revise los datos antes de modificarlos", null),
                BorderLayout.NORTH);
        panelDetalle.add(Componentes.desplazable(detalle), BorderLayout.CENTER);
        panelDetalle.add(Componentes.barraAcciones(new Boton("Modificar", Boton.Variante.PRIMARIO, e -> abrirFormulario())),
                BorderLayout.SOUTH);
        agregarPanel(PANEL_DETALLE, panelDetalle);

        PanelTarjeta panelFormulario = new PanelTarjeta(new BorderLayout(0, 8));
        panelFormulario.add(Componentes.cabeceraSeccion("Escriba la nueva información", null, null), BorderLayout.NORTH);
        desplazamientoFormulario = Componentes.desplazable(formulario);
        panelFormulario.add(desplazamientoFormulario, BorderLayout.CENTER);
        panelFormulario.add(Componentes.barraAcciones(
                new Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> mostrarPanel(PANEL_DETALLE)),
                new Boton("Enviar", Boton.Variante.PRIMARIO, e -> enviar())), BorderLayout.SOUTH);
        agregarPanel(PANEL_FORMULARIO, panelFormulario);
    }

    protected abstract Rol rolValidacion(T persona);

    protected abstract void actualizar(T persona, DatosPerfil datos) throws ExcepcionBaseDatos, ExcepcionNegocio;

    protected abstract String nombreEntidad();

    @Override
    protected void mostrarSeleccion(T persona) {
        detalle.limpiar();
        DetallesPersona.detallados(detalle, persona);
        detalle.terminar();
        mostrarPanel(PANEL_DETALLE);
    }

    private void abrirFormulario() {
        formulario.cargar(seleccionado);
        desplazamientoFormulario.getVerticalScrollBar().setValue(0);
        mostrarPanel(PANEL_FORMULARIO);
    }

    private void enviar() {
        DatosPerfil datos = formulario.obtenerDatos();
        ResultadoValidacion r = nav.servicios().validarDatos()
                .validar(datos, rolValidacion(seleccionado), seleccionado);
        if (r.getCodigo() == CodigoResultadoValidacion.ERROR_CONEXION_BD) {
            Mensajes.errorBaseDatos(this, r.getMensaje());
            return;
        }
        if (!r.isValido()) {
            if (!Mensajes.errorDatosReintentar(this, r.getMensaje())) {
                volver();
            }
            return;
        }
        try {
            actualizar(seleccionado, datos);
            Mensajes.exito(this, "Modificación exitosa", "Los datos del " + nombreEntidad() + " "
                    + seleccionado.getNombreCompleto() + " fueron actualizados.");
            volver();
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
        } catch (ExcepcionNegocio ex) {
            if (!Mensajes.errorDatosReintentar(this, ex.getMessage())) {
                volver();
            }
        }
    }
}
