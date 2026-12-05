package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Distribuidor;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.CatalogoIncompleto;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoModificacionPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoModificacionPerfil.Codigo;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.SolicitudValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.TipoPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.GeneradorSal;

import java.util.Objects;
import java.util.Optional;

/**
 * CU-DIST-003 Modificar Perfil Distribuidor ({@code ServicioPerfilDistribuidor.modificarPerfil} del modelo v15). Sigue
 * «Capturar datos» → «ACC-005 Validar Datos» → «¿Resultado?» → «Actualizar datos en el almacén Distribuidor». Por la
 * decisión T1 = a se editan los datos personales, el usuario, la contraseña (opcional) y el código; la categoría no.
 *
 * @trace CU-DIST-003 DA-DIST-003
 */
public class ServicioModificarPerfilDistribuidor implements ModificarPerfilDistribuidor {
    static final String MENSAJE_SIN_DISTRIBUIDOR = "No se encontró el perfil del distribuidor seleccionado.";

    private final IRepositorioUsuarios usuarios;
    private final IRepositorioPersonas personas;
    private final CatalogosPerfil catalogos;
    private final ValidarDatos validarDatos;
    private final GeneradorSal generadorSal;

    public ServicioModificarPerfilDistribuidor(IRepositorioUsuarios usuarios, IRepositorioPersonas personas,
                                       CatalogosPerfil catalogos, ValidarDatos validarDatos, GeneradorSal generadorSal) {
        this.usuarios = Objects.requireNonNull(usuarios, "usuarios");
        this.personas = Objects.requireNonNull(personas, "personas");
        this.catalogos = Objects.requireNonNull(catalogos, "catalogos");
        this.validarDatos = Objects.requireNonNull(validarDatos, "validarDatos");
        this.generadorSal = Objects.requireNonNull(generadorSal, "generadorSal");
    }

    /** @param nombreUsuario cuenta del distribuidor elegido en la lista (los ids de la GUI no son los de PostgreSQL) */
    @Override
    public ResultadoModificacionPerfil modificarPerfilDistribuidor(String nombreUsuario, DatosPerfil datos) {
        try {
            return modificar(Objects.requireNonNullElse(nombreUsuario, ""), Objects.requireNonNull(datos, "datos"));
        } catch (ErrorAccesoDatos | CatalogoIncompleto e) {
            // @trace CU-DIST-003/FE-2: «Error al conectar a la base de datos».
            return new ResultadoModificacionPerfil(Codigo.ERROR_CONEXION_BD, e.getMessage());
        }
    }

    private ResultadoModificacionPerfil modificar(String nombreUsuario, DatosPerfil datos) {
        Optional<Distribuidor> encontrado = usuarios.buscarPorNombreUsuario(nombreUsuario).flatMap(personas::buscarPorCuenta)
                .filter(Distribuidor.class::isInstance).map(Distribuidor.class::cast);
        if (encontrado.isEmpty()) {
            return new ResultadoModificacionPerfil(Codigo.PERFIL_NO_ENCONTRADO, MENSAJE_SIN_DISTRIBUIDOR);
        }
        Distribuidor distribuidor = encontrado.get();
        ResultadoValidacion validacion = validarDatos.validarDatos(
                SolicitudValidacion.alModificar(TipoPerfil.DISTRIBUIDOR, datos, distribuidor.id().orElse(null)));
        if (validacion.codigo() == CodigoResultadoValidacion.ERROR_CONEXION_BD) {
            return new ResultadoModificacionPerfil(Codigo.ERROR_CONEXION_BD, validacion.mensaje());
        }
        if (!validacion.valido()) {
            // @trace CU-DIST-003/FE-1: «¿Resultado?» = False.
            return new ResultadoModificacionPerfil(Codigo.DATOS_NO_VALIDOS, validacion.mensaje());
        }
        AplicadorDatosPerfil.aplicarDatosPersonales(distribuidor, datos, catalogos);
        // @trace CU-DIST-003/FA-1 (T1 = a): usuario, contraseña nueva con sal nueva (RNF-07) y código.
        AplicadorDatosPerfil.aplicarCuenta(distribuidor.cuenta(), datos, generadorSal);
        distribuidor.cambiarCodigoDistribuidor(datos.codigoDistribuidor);
        personas.guardar(distribuidor);
        return new ResultadoModificacionPerfil(Codigo.CAMBIOS_GUARDADOS, "");
    }
}
