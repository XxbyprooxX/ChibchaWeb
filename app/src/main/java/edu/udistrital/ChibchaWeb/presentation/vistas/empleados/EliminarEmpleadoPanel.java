package edu.udistrital.ChibchaWeb.presentation.vistas.empleados;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Empleado;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioPerfiles;
import edu.udistrital.ChibchaWeb.presentation.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.presentation.componentes.ModeloTabla;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.presentation.vistas.comun.VistaEliminarPerfil;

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
