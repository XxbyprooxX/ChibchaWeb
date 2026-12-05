package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Distribuidor;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoEliminacionDistribuidor;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoEliminacionDistribuidor.Codigo;

import java.util.Objects;
import java.util.Optional;

/**
 * CU-DIST-004 Eliminar Perfil Distribuidor ({@code ServicioPerfilDistribuidor.eliminarPerfil} del modelo v15). Sigue
 * «Seleccionar distribuidor» → «Eliminar perfil». Por la decisión T4 = a se borran el distribuidor y su cuenta
 * ({@code eliminarCuenta}; el DA toca los almacenes Distribuidor y Usuario).
 *
 * @trace CU-DIST-004 DA-DIST-004
 */
public class ServicioEliminarPerfilDistribuidor implements EliminarPerfilDistribuidor {
    static final String MENSAJE_SIN_DISTRIBUIDOR = "No se encontró el perfil del distribuidor seleccionado.";

    private final IRepositorioUsuarios usuarios;
    private final IRepositorioPersonas personas;

    public ServicioEliminarPerfilDistribuidor(IRepositorioUsuarios usuarios, IRepositorioPersonas personas) {
        this.usuarios = Objects.requireNonNull(usuarios, "usuarios");
        this.personas = Objects.requireNonNull(personas, "personas");
    }

    /** @param nombreUsuario cuenta del distribuidor elegido en la lista */
    @Override
    public ResultadoEliminacionDistribuidor eliminarPerfilDistribuidor(String nombreUsuario) {
        try {
            return eliminar(Objects.requireNonNullElse(nombreUsuario, "").trim());
        } catch (ErrorAccesoDatos e) {
            // @trace CU-DIST-004/FE-1: «Error al conectar a la base de datos».
            return new ResultadoEliminacionDistribuidor(Codigo.ERROR_CONEXION_BD, e.getMessage());
        }
    }

    private ResultadoEliminacionDistribuidor eliminar(String nombreUsuario) {
        Optional<Distribuidor> distribuidor = usuarios.buscarPorNombreUsuario(nombreUsuario)
                .flatMap(personas::buscarPorCuenta).filter(Distribuidor.class::isInstance).map(Distribuidor.class::cast);
        if (distribuidor.isEmpty()) {
            return new ResultadoEliminacionDistribuidor(Codigo.PERFIL_NO_ENCONTRADO, MENSAJE_SIN_DISTRIBUIDOR);
        }
        personas.eliminar(distribuidor.get());
        return new ResultadoEliminacionDistribuidor(Codigo.PERFIL_ELIMINADO, "");
    }
}
