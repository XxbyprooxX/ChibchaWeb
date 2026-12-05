package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Empleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoEliminacionEmpleado;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoEliminacionEmpleado.Codigo;

import java.util.Objects;
import java.util.Optional;

/**
 * CU-EMP-004 Eliminar Perfil Empleado ({@code ServicioPerfilEmpleado.eliminarPerfil} del modelo v15): «Eliminar
 * perfil» borra el empleado y su cuenta de los almacenes Empleado y Usuario (decisión V3 = a). Por la decisión V4 = a
 * el usuario en sesión no puede eliminar su propio perfil.
 *
 * @trace CU-EMP-004 DA-EMP-004
 */
public class ServicioEliminarPerfilEmpleado implements EliminarPerfilEmpleado {
    static final String MENSAJE_PROPIO = "No puede eliminar su propio perfil mientras tiene la sesión activa.";
    static final String MENSAJE_SIN_EMPLEADO = "No se encontró el perfil del empleado seleccionado.";

    private final IRepositorioUsuarios usuarios;
    private final IRepositorioPersonas personas;

    public ServicioEliminarPerfilEmpleado(IRepositorioUsuarios usuarios, IRepositorioPersonas personas) {
        this.usuarios = Objects.requireNonNull(usuarios, "usuarios");
        this.personas = Objects.requireNonNull(personas, "personas");
    }

    /**
     * @param nombreUsuarioEmpleado cuenta del empleado elegido en la lista
     * @param nombreUsuarioSesion   cuenta del Administrador o del Personal RR.HH. en sesión
     */
    @Override
    public ResultadoEliminacionEmpleado eliminarPerfilEmpleado(String nombreUsuarioEmpleado, String nombreUsuarioSesion) {
        String elegido = Objects.requireNonNullElse(nombreUsuarioEmpleado, "").trim();
        if (elegido.equalsIgnoreCase(Objects.requireNonNullElse(nombreUsuarioSesion, "").trim())) {
            // @trace CU-EMP-004/FE-1 (V4 = a): no se elimina el propio perfil.
            return new ResultadoEliminacionEmpleado(Codigo.PROPIO_PERFIL, MENSAJE_PROPIO);
        }
        try {
            return eliminar(elegido);
        } catch (ErrorAccesoDatos e) {
            // @trace CU-EMP-004/FE-2: «Error al conectar a la base de datos».
            return new ResultadoEliminacionEmpleado(Codigo.ERROR_CONEXION_BD, e.getMessage());
        }
    }

    private ResultadoEliminacionEmpleado eliminar(String nombreUsuario) {
        Optional<Empleado> empleado = usuarios.buscarPorNombreUsuario(nombreUsuario).flatMap(personas::buscarPorCuenta)
                .filter(Empleado.class::isInstance).map(Empleado.class::cast);
        if (empleado.isEmpty()) {
            return new ResultadoEliminacionEmpleado(Codigo.PERFIL_NO_ENCONTRADO, MENSAJE_SIN_EMPLEADO);
        }
        personas.eliminar(empleado.get());
        return new ResultadoEliminacionEmpleado(Codigo.PERFIL_ELIMINADO, "");
    }
}
