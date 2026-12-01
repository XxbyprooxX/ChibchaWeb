package edu.udistrital.ChibchaWeb.vista.vistas.empleados;

import edu.udistrital.ChibchaWeb.controlador.puertos.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.DatosPerfil;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Empleado;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Rol;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioPerfiles;
import edu.udistrital.ChibchaWeb.vista.componentes.FormularioPerfil;
import edu.udistrital.ChibchaWeb.vista.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.vista.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.vista.vistas.comun.VistaCrearPerfil;

/** EMP-002 Crear Perfil Empleado: formulario de registro de empleado con opciones Enviar y Cancelar. */
public class CrearEmpleadoPanel extends VistaCrearPerfil {
    private final PuertoCrearPerfilEmpleado servicio;

    public CrearEmpleadoPanel(Navegador nav) {
        super(nav, "Crear Perfil Empleado",
                "EMP-002 · Nombre, ID empleado, cédula, usuario, correo, contraseña temporal, rol y teléfono.",
                Rutas.EMPLEADOS, FormularioPerfil.Modo.CREAR_EMPLEADO);
        this.servicio = nav.servicios().crearPerfilEmpleado();
    }

    @Override
    protected Rol rolValidacion(DatosPerfil datos) {
        return datos.area == null ? Rol.EMPLEADO : datos.area.getRolAsociado();
    }

    @Override
    protected String crear(DatosPerfil datos) throws ExcepcionBaseDatos, ExcepcionNegocio {
        Empleado e = servicio.crearEmpleado(datos);
        return "Se registró el empleado " + e.getNombreCompleto() + " (" + e.getCodigoEmpleado() + ") en el área "
                + e.getArea().getNombre() + ".";
    }
}
