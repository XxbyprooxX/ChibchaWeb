package edu.udistrital.ChibchaWeb.controlador;

import edu.udistrital.ChibchaWeb.controlador.mappers.ValidacionMapper;
import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoModificarPerfilEmpleado;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.DatosPerfil;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Empleado;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioPerfiles;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoModificacionPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ModificarPerfilEmpleado;

import java.util.List;
import java.util.Objects;
import java.util.logging.Logger;

/**
 * Controlador de EMP-003 ({@code ModificarEmpleadoPanel}). La lista de empleados sale de la copia de la GUI, que el
 * espejo mantiene al día (V2 = a). «Actualizar datos en el almacén Empleado» va a la Capa de Servicios
 * ({@link ModificarPerfilEmpleado}); después el mismo cambio se deja en la GUI, salvo la contraseña (la cuenta se sigue
 * resolviendo por PostgreSQL, como en CLI-002).
 *
 * @trace CU-EMP-003 DA-EMP-003
 */
public class ModificarPerfilEmpleadoControlador implements PuertoModificarPerfilEmpleado {
    private static final Logger LOG = Logger.getLogger(ModificarPerfilEmpleadoControlador.class.getName());

    private final ModificarPerfilEmpleado modificar;
    private final ServicioPerfiles espejoGui;

    public ModificarPerfilEmpleadoControlador(ModificarPerfilEmpleado modificar, ServicioPerfiles espejoGui) {
        this.modificar = Objects.requireNonNull(modificar, "modificar");
        this.espejoGui = Objects.requireNonNull(espejoGui, "espejoGui");
    }

    /** «Mostrar lista de empleados con opción Seleccionar». */
    @Override
    public List<Empleado> empleados() throws ExcepcionBaseDatos {
        return espejoGui.empleados();
    }

    @Override
    public void actualizarEmpleado(Empleado e, DatosPerfil d) throws ExcepcionBaseDatos, ExcepcionNegocio {
        ResultadoModificacionPerfil r = modificar.modificarPerfilEmpleado(e.getNombreUsuario(), ValidacionMapper.aDatos(d));
        switch (r.codigo()) {
            case CAMBIOS_GUARDADOS -> reflejarEnLaGui(e, d);
            case ERROR_CONEXION_BD -> throw new ExcepcionBaseDatos(r.mensaje());
            default -> throw new ExcepcionNegocio(r.mensaje());
        }
    }

    /** Ya guardado en PostgreSQL: un fallo aquí no se informa como «no se guardó». */
    private void reflejarEnLaGui(Empleado e, DatosPerfil d) {
        boolean incluyeCredencial = d.incluyeCredencial;
        try {
            d.incluyeCredencial = false;
            espejoGui.actualizarEmpleado(e, d);
        } catch (ExcepcionBaseDatos | RuntimeException ex) {
            LOG.warning("EMP-003 guardó en PostgreSQL pero no se pudo reflejar en la GUI: " + ex.getMessage());
        } finally {
            d.incluyeCredencial = incluyeCredencial;
        }
    }
}
