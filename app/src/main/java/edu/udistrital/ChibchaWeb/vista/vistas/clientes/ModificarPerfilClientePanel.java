package edu.udistrital.ChibchaWeb.vista.vistas.clientes;

import edu.udistrital.ChibchaWeb.controlador.puertos.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.CodigoResultadoValidacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.DatosPerfil;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Rol;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioPerfiles;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.Sesion;
import edu.udistrital.ChibchaWeb.vista.componentes.Boton;
import edu.udistrital.ChibchaWeb.vista.componentes.Componentes;
import edu.udistrital.ChibchaWeb.vista.componentes.FormularioPerfil;
import edu.udistrital.ChibchaWeb.vista.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.vista.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.vista.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.vista.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.vista.navegacion.Vista;

import javax.swing.JScrollPane;
import java.awt.BorderLayout;

/** CLI-002 Modificar Perfil Cliente: formulario con datos actuales y opciones Guardar y Cancelar. */
public class ModificarPerfilClientePanel extends Vista {
    private final PuertoModificarPerfilCliente servicio;
    private final FormularioPerfil formulario;
    private final JScrollPane desplazamiento;

    public ModificarPerfilClientePanel(Navegador nav) {
        super(nav, "Modificar Perfil", "CLI-002 · Edite sus datos personales y su modo de pago.", Rutas.CLIENTES);
        this.servicio = nav.servicios().modificarPerfilCliente();
        this.formulario = new FormularioPerfil(FormularioPerfil.Modo.EDICION_CLIENTE, nav.servicios().catalogos());
        PanelTarjeta tarjeta = new PanelTarjeta(new BorderLayout());
        tarjeta.conRelleno(22, 26);
        tarjeta.add(formulario, BorderLayout.CENTER);
        desplazamiento = Componentes.desplazable(tarjeta);
        getContenido().add(desplazamiento, BorderLayout.CENTER);
        getContenido().add(Componentes.barraAcciones(
                new Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> volver()),
                new Boton("Guardar", Boton.Variante.PRIMARIO, e -> guardar())), BorderLayout.SOUTH);
    }

    @Override
    public void alMostrar() {
        formulario.cargar(Sesion.persona());
        desplazamiento.getVerticalScrollBar().setValue(0);
    }

    private void guardar() {
        Cliente cliente = (Cliente) Sesion.persona();
        DatosPerfil datos = formulario.obtenerDatos();
        ResultadoValidacion r = servicio.validar(datos, Rol.CLIENTE, cliente);
        if (r.getCodigo() == CodigoResultadoValidacion.ERROR_CONEXION_BD) {
            Mensajes.errorBaseDatos(this, r.getMensaje());
            return;
        }
        if (!r.isValido()) {
            Mensajes.error(this, "Error en los datos · " + r.getCodigo().getEtiqueta(), r.getMensaje());
            return;
        }
        try {
            servicio.actualizarCliente(cliente, datos);
            Mensajes.exito(this, "Cambios guardados", "Los datos de su perfil fueron actualizados correctamente.");
            volver();
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
        } catch (ExcepcionNegocio ex) {
            Mensajes.error(this, "Error en los datos", ex.getMessage());
        }
    }
}
