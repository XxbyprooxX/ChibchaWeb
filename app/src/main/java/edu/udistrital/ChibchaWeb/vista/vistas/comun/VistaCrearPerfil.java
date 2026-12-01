package edu.udistrital.ChibchaWeb.vista.vistas.comun;

import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.CodigoResultadoValidacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.DatosPerfil;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Rol;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ValidadorDatos;
import edu.udistrital.ChibchaWeb.vista.componentes.Boton;
import edu.udistrital.ChibchaWeb.vista.componentes.Componentes;
import edu.udistrital.ChibchaWeb.vista.componentes.FormularioPerfil;
import edu.udistrital.ChibchaWeb.vista.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.vista.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.vista.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.vista.navegacion.Vista;

import javax.swing.JScrollPane;
import java.awt.BorderLayout;

/**
 * Flujo de creación (EMP-002 / DIST-002): formulario con Enviar y Cancelar → ACC-005 Validar Datos →
 * "Reintentar / Salir" ante error → guardar credenciales y datos → mensaje de registro exitoso.
 */
public abstract class VistaCrearPerfil extends Vista {
    private final FormularioPerfil formulario;
    private final JScrollPane desplazamiento;

    protected VistaCrearPerfil(Navegador nav, String titulo, String descripcion, String rutaPadre,
                               FormularioPerfil.Modo modo) {
        super(nav, titulo, descripcion, rutaPadre);
        formulario = new FormularioPerfil(modo, nav.servicios().catalogos());
        PanelTarjeta tarjeta = new PanelTarjeta(new BorderLayout());
        tarjeta.conRelleno(22, 26);
        tarjeta.add(formulario, BorderLayout.CENTER);
        desplazamiento = Componentes.desplazable(tarjeta);
        getContenido().add(desplazamiento, BorderLayout.CENTER);
        getContenido().add(Componentes.barraAcciones(
                new Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> volver()),
                new Boton("Enviar", Boton.Variante.PRIMARIO, e -> enviar())), BorderLayout.SOUTH);
    }

    protected abstract Rol rolValidacion(DatosPerfil datos);

    protected abstract String crear(DatosPerfil datos) throws ExcepcionBaseDatos, ExcepcionNegocio;

    @Override
    public void alMostrar() {
        formulario.limpiar();
        desplazamiento.getVerticalScrollBar().setValue(0);
    }

    private void enviar() {
        DatosPerfil datos = formulario.obtenerDatos();
        ResultadoValidacion r = nav.servicios().validarDatos().validar(datos, rolValidacion(datos), null);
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
            String nombre = crear(datos);
            Mensajes.exito(this, "Registro exitoso", nombre + "\nUsuario: " + datos.nombreUsuario
                    + "\nContraseña temporal: " + datos.credencial);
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
