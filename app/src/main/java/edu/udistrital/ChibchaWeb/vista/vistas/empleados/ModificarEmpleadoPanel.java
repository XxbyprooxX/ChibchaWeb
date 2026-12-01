package edu.udistrital.ChibchaWeb.vista.vistas.empleados;

import edu.udistrital.ChibchaWeb.controlador.puertos.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.DatosPerfil;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Empleado;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Rol;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioPerfiles;
import edu.udistrital.ChibchaWeb.vista.componentes.FormularioPerfil;
import edu.udistrital.ChibchaWeb.vista.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.vista.componentes.ModeloTabla;
import edu.udistrital.ChibchaWeb.vista.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.vista.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.vista.vistas.comun.VistaModificarPerfil;

import java.util.List;

/** EMP-003 Modificar Perfil Empleado. */
public class ModificarEmpleadoPanel extends VistaModificarPerfil<Empleado> {
    private final PuertoModificarPerfilEmpleado servicio;

    public ModificarEmpleadoPanel(Navegador nav) {
        super(nav, "Modificar Perfil Empleado", "EMP-003 · Seleccione el empleado y elija la información a cambiar.",
                Rutas.EMPLEADOS, "Empleados", "ME", FormularioPerfil.Modo.EDITAR_EMPLEADO);
        this.servicio = nav.servicios().modificarPerfilEmpleado();
    }

    static ModeloTabla<Empleado> modeloEmpleados() {
        return new ModeloTabla<Empleado>()
                .columna("ID", Empleado::getCodigoEmpleado)
                .columna("Nombre", Empleado::getNombreCompleto)
                .columna("Usuario", Empleado::getNombreUsuario)
                .columna("Área", e -> e.getArea().getNombre());
    }

    @Override
    protected ModeloTabla<Empleado> columnas() {
        return modeloEmpleados();
    }

    @Override
    protected List<Empleado> cargarLista() {
        try {
            return servicio.empleados();
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
            return List.of();
        }
    }

    @Override
    protected Rol rolValidacion(Empleado persona) {
        return persona.getArea().getRolAsociado();
    }

    @Override
    protected void actualizar(Empleado persona, DatosPerfil datos) throws ExcepcionBaseDatos, ExcepcionNegocio {
        servicio.actualizarEmpleado(persona, datos);
    }

    @Override
    protected String nombreEntidad() {
        return "empleado";
    }
}
