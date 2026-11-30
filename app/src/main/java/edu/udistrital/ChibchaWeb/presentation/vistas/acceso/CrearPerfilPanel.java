package edu.udistrital.ChibchaWeb.presentation.vistas.acceso;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.CodigoResultadoValidacion;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.DatosPerfil;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Rol;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioPerfiles;
import edu.udistrital.ChibchaWeb.presentation.componentes.Boton;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.componentes.EncabezadoVista;
import edu.udistrital.ChibchaWeb.presentation.componentes.FormularioPerfil;
import edu.udistrital.ChibchaWeb.presentation.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.presentation.principal.PanelAcceso;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import java.awt.BorderLayout;
import java.awt.FlowLayout;

/**
 * ACC-004 Crear Perfil (incluye ACC-005 Validar Datos y ACC-006 Autenticación en dos pasos).
 * Formulario de registro con opciones Confirmar y Cancelar.
 */
public class CrearPerfilPanel extends JPanel {
    private final PanelAcceso acceso;
    private final PuertoCrearPerfil servicio;
    private final FormularioPerfil formulario;
    private final JScrollPane desplazamiento;

    public CrearPerfilPanel(PanelAcceso acceso) {
        super(new BorderLayout(0, 16));
        this.servicio = acceso.servicios().crearPerfil();
        this.formulario = new FormularioPerfil(FormularioPerfil.Modo.REGISTRO_CLIENTE, acceso.servicios().catalogos());
        this.acceso = acceso;
        setBackground(Tema.FONDO);
        setBorder(BorderFactory.createEmptyBorder(24, 32, 24, 32));
        add(new EncabezadoVista("Crear perfil de cliente",
                "ACC-004 · Complete sus datos personales, el paquete de hosting y la tarjeta de crédito.",
                e -> cancelar()), BorderLayout.NORTH);
        PanelTarjeta tarjeta = new PanelTarjeta(new BorderLayout());
        tarjeta.conRelleno(22, 26);
        tarjeta.add(formulario, BorderLayout.CENTER);
        desplazamiento = Componentes.desplazable(tarjeta);
        add(desplazamiento, BorderLayout.CENTER);
        Boton confirmar = new Boton("Confirmar", Boton.Variante.PRIMARIO, e -> confirmar());
        Boton cancelar = new Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> cancelar());
        add(Componentes.filaBotones(FlowLayout.RIGHT, cancelar, confirmar), BorderLayout.SOUTH);
    }

    public void alMostrar() {
        servicio.nuevoRegistro();
        formulario.limpiar();
        desplazamiento.getVerticalScrollBar().setValue(0);
    }

    private void cancelar() {
        acceso.mostrar(PanelAcceso.INICIO);
    }

    private void confirmar() {
        DatosPerfil datos = formulario.obtenerDatos();
        ResultadoValidacion r = servicio.validar(datos, Rol.CLIENTE, null);
        if (r.getCodigo() == CodigoResultadoValidacion.ERROR_CONEXION_BD) {
            Mensajes.errorBaseDatos(this, r.getMensaje());
            return;
        }
        if (!r.isValido()) {
            Mensajes.error(this, "Error en los datos · " + r.getCodigo().getEtiqueta(), r.getMensaje());
            if (servicio.registroCerrado()) {
                // @trace CU-ACC-004/FE-2: «¿Intentos fallidos < 3?» = No → cerrar y mostrar el inicio (DA-ACC-004).
                acceso.mostrar(PanelAcceso.INICIO);
            }
            return;
        }
        if (!VerificacionCorreoDialog.verificar(this, datos.correo, acceso.servicios().verificacionCorreo(datos.correo))) {
            Mensajes.advertencia(this, "Correo no verificado",
                    "No se creó el perfil porque el correo electrónico no fue verificado.");
            acceso.mostrar(PanelAcceso.INICIO);
            return;
        }
        try {
            servicio.crearCliente(datos);
            Mensajes.exito(this, "Registro exitoso",
                    "Su perfil fue creado. Ya puede iniciar sesión con el usuario \"" + datos.nombreUsuario + "\".");
            acceso.mostrar(PanelAcceso.INICIO);
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
        } catch (ExcepcionNegocio ex) {
            Mensajes.error(this, "No se creó el perfil", ex.getMessage());
        }
    }
}
