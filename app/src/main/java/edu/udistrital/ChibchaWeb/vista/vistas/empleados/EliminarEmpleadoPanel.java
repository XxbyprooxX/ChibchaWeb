package edu.udistrital.ChibchaWeb.vista.vistas.empleados;

import edu.udistrital.ChibchaWeb.controlador.puertos.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Empleado;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioPerfiles;
import edu.udistrital.ChibchaWeb.vista.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.vista.componentes.ModeloTabla;
import edu.udistrital.ChibchaWeb.vista.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.vista.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.vista.vistas.comun.VistaEliminarPerfil;

import java.util.List;

/** EMP-004 Eliminar Perfil Empleado. */
public class EliminarEmpleadoPanel extends VistaEliminarPerfil<Empleado> {
    private final PuertoEliminarPerfilEmpleado servicio;

    public EliminarEmpleadoPanel(Navegador nav) {
        super(nav, "Eliminar Perfil Empleado", "EMP-004 · Seleccione el empleado cuyo perfil desea eliminar.",
                Rutas.EMPLEADOS, "Empleados", "EE");
        this.servicio = nav.servicios().eliminarPerfilEmpleado();
    }

    @Override
    protected ModeloTabla<Empleado> columnas() {
        return ModificarEmpleadoPanel.modeloEmpleados();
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
    protected void eliminar(Empleado persona) throws ExcepcionBaseDatos, ExcepcionNegocio {
        servicio.eliminarEmpleado(persona);
    }
}
