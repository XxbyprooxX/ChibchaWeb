package edu.udistrital.ChibchaWeb.vista.vistas.distribuidores;

import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.puertos.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.DatosPerfil;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Distribuidor;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Rol;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioPerfiles;
import edu.udistrital.ChibchaWeb.vista.componentes.FormularioPerfil;
import edu.udistrital.ChibchaWeb.vista.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.vista.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.vista.vistas.comun.VistaCrearPerfil;

/** DIST-002 Crear Perfil Distribuidor: formulario de registro con opciones Enviar y Cancelar. */
public class CrearDistribuidorPanel extends VistaCrearPerfil {
    private final PuertoCrearPerfilDistribuidor servicio;

    public CrearDistribuidorPanel(Navegador nav) {
        super(nav, "Crear Perfil Distribuidor",
                "DIST-002 · Nombre, ID distribuidor, cédula/NIT, usuario, correo, contraseña temporal y teléfono.",
                Rutas.DISTRIBUIDORES, FormularioPerfil.Modo.CREAR_DISTRIBUIDOR);
        this.servicio = nav.servicios().crearPerfilDistribuidor();
    }

    @Override
    protected Rol rolValidacion(DatosPerfil datos) {
        return Rol.DISTRIBUIDOR;
    }

    @Override
    protected String crear(DatosPerfil datos) throws ExcepcionBaseDatos, ExcepcionNegocio {
        Distribuidor d = servicio.crearDistribuidor(datos);
        return "Se registró el distribuidor " + d.getNombreCompleto() + " (" + d.getCodigoDistribuidor()
                + ") en la categoría " + d.getCategoria().getNombre() + ".";
    }
}
