package edu.udistrital.ChibchaWeb.controlador;

import edu.udistrital.ChibchaWeb.controlador.mappers.ValidacionMapper;
import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoCrearPerfilEmpleado;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.DatosPerfil;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Empleado;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoCrearPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoCrearPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.CrearPerfilEmpleado;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;

/**
 * Controlador de EMP-002 ({@code CrearEmpleadoPanel}). La pantalla valida antes con ACC-005; aquí la Capa de Servicios
 * vuelve a validar contra PostgreSQL y guarda. El empleado nuevo también queda en la copia de la GUI (V2 = a, la deja
 * el Repository en transición), y es el que se devuelve a la pantalla.
 *
 * @trace CU-EMP-002 DA-EMP-002
 */
public class CrearPerfilEmpleadoControlador implements PuertoCrearPerfilEmpleado {
    private final CrearPerfilEmpleado crear;
    private final Function<String, Optional<Empleado>> empleadoEnLaGui;

    public CrearPerfilEmpleadoControlador(CrearPerfilEmpleado crear, Function<String, Optional<Empleado>> empleadoEnLaGui) {
        this.crear = Objects.requireNonNull(crear, "crear");
        this.empleadoEnLaGui = Objects.requireNonNull(empleadoEnLaGui, "empleadoEnLaGui");
    }

    @Override
    public Empleado crearEmpleado(DatosPerfil d) throws ExcepcionBaseDatos, ExcepcionNegocio {
        ResultadoCrearPerfil r = crear.crearPerfilEmpleado(ValidacionMapper.aDatos(d));
        if (r.codigo() == CodigoCrearPerfil.ERROR_CONEXION_BD) {
            throw new ExcepcionBaseDatos(r.mensaje());
        }
        if (r.codigo() != CodigoCrearPerfil.PERFIL_CREADO) {
            throw new ExcepcionNegocio(r.mensaje());
        }
        return empleadoEnLaGui.apply(d.nombreUsuario.trim())
                .orElseThrow(() -> new ExcepcionBaseDatos("El empleado se guardó, pero no se pudo mostrar en la pantalla."));
    }
}
