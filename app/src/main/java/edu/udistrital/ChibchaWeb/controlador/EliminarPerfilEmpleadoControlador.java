package edu.udistrital.ChibchaWeb.controlador;

import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoEliminarPerfilEmpleado;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Empleado;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioPerfiles;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.Sesion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoEliminacionEmpleado;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.EliminarPerfilEmpleado;

import java.util.List;
import java.util.Objects;

/**
 * Controlador de EMP-004 ({@code EliminarEmpleadoPanel}). La lista sale de la copia de la GUI; «Eliminar perfil» va a
 * la Capa de Servicios ({@link EliminarPerfilEmpleado}) con la cuenta del usuario en sesión (V4 = a) y, si se borró,
 * el empleado y su cuenta salen también de la GUI (V2 = a). «Cancelar» es de la pantalla.
 *
 * @trace CU-EMP-004 DA-EMP-004
 */
public class EliminarPerfilEmpleadoControlador implements PuertoEliminarPerfilEmpleado {
    private final EliminarPerfilEmpleado eliminar;
    private final ServicioPerfiles listaGui;
    private final AlmacenDatos almacen;

    public EliminarPerfilEmpleadoControlador(EliminarPerfilEmpleado eliminar, ServicioPerfiles listaGui,
                                             AlmacenDatos almacen) {
        this.eliminar = Objects.requireNonNull(eliminar, "eliminar");
        this.listaGui = Objects.requireNonNull(listaGui, "listaGui");
        this.almacen = Objects.requireNonNull(almacen, "almacen");
    }

    /** «Mostrar lista de empleados con opción Seleccionar». */
    @Override
    public List<Empleado> empleados() throws ExcepcionBaseDatos {
        return listaGui.empleados();
    }

    @Override
    public void eliminarEmpleado(Empleado e) throws ExcepcionBaseDatos, ExcepcionNegocio {
        String enSesion = Sesion.activa() ? Sesion.usuario().getNombreUsuario() : "";
        ResultadoEliminacionEmpleado r = eliminar.eliminarPerfilEmpleado(e.getNombreUsuario(), enSesion);
        switch (r.codigo()) {
            case PERFIL_ELIMINADO -> {
                almacen.empleados.remove(e);
                almacen.usuarios.remove(e.getUsuario());
            }
            case ERROR_CONEXION_BD -> throw new ExcepcionBaseDatos(r.mensaje());
            default -> throw new ExcepcionNegocio(r.mensaje());
        }
    }
}
