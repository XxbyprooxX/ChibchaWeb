package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Distribuidor;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.ParametroSistema;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Rol;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.CatalogoIncompleto;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioParametros;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioRoles;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoCrearPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoCrearPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.SolicitudValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.TipoPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.GeneradorSal;

import java.util.Objects;

/**
 * CU-DIST-002 Crear Perfil Distribuidor ({@code ServicioPerfilDistribuidor.crearPerfil} del modelo v15). Sigue
 * «Capturar información» → «ACC-005 Validar Datos» → «¿Resultado?» → «Guardar credenciales en el almacén Usuario» →
 * «Guardar datos del distribuidor». El distribuidor nace con la categoría inicial (la de menor umbral de ventas, la
 * resuelve {@link EnsambladorPersona}). La cuenta recibe una sal nueva, el rol del parámetro {@code ROL_DISTRIBUIDOR}
 * y queda ACTIVA. Cuenta y distribuidor se guardan en una transacción.
 *
 * @trace CU-DIST-002 DA-DIST-002
 */
public class ServicioCrearPerfilDistribuidor implements CrearPerfilDistribuidor {
    static final String MENSAJE_CREADO = "El distribuidor %s fue registrado.";

    private final ValidarDatos validarDatos;
    private final EnsambladorPersona ensamblador;
    private final IRepositorioPersonas personas;
    private final IRepositorioRoles roles;
    private final IRepositorioParametros parametros;
    private final GeneradorSal generadorSal;

    public ServicioCrearPerfilDistribuidor(ValidarDatos validarDatos, CatalogosPerfil catalogos, IRepositorioPersonas personas,
                                   IRepositorioRoles roles, IRepositorioParametros parametros, GeneradorSal generadorSal) {
        this.validarDatos = Objects.requireNonNull(validarDatos, "validarDatos");
        this.personas = Objects.requireNonNull(personas, "personas");
        this.ensamblador = new EnsambladorPersona(Objects.requireNonNull(catalogos, "catalogos"), personas);
        this.roles = Objects.requireNonNull(roles, "roles");
        this.parametros = Objects.requireNonNull(parametros, "parametros");
        this.generadorSal = Objects.requireNonNull(generadorSal, "generadorSal");
    }

    @Override
    public ResultadoCrearPerfil crearPerfilDistribuidor(DatosPerfil datos) {
        try {
            return crear(SolicitudValidacion.alCrear(TipoPerfil.DISTRIBUIDOR, Objects.requireNonNull(datos, "datos")));
        } catch (ErrorAccesoDatos | CatalogoIncompleto e) {
            // @trace CU-DIST-002/FE-2: «Error al conectar a la base de datos».
            return new ResultadoCrearPerfil(CodigoCrearPerfil.ERROR_CONEXION_BD, e.getMessage());
        }
    }

    private ResultadoCrearPerfil crear(SolicitudValidacion solicitud) {
        ResultadoValidacion validacion = validarDatos.validarDatos(solicitud);
        if (validacion.codigo() == CodigoResultadoValidacion.ERROR_CONEXION_BD) {
            return new ResultadoCrearPerfil(CodigoCrearPerfil.ERROR_CONEXION_BD, validacion.mensaje());
        }
        if (!validacion.valido()) {
            // @trace CU-DIST-002/FE-1: «¿Resultado?» = False.
            return new ResultadoCrearPerfil(CodigoCrearPerfil.DATOS_NO_VALIDOS, validacion.mensaje());
        }
        Distribuidor distribuidor = (Distribuidor) ensamblador.ensamblar(solicitud).persona();
        Rol rolDistribuidor = roles.buscarPorCodigo(LectorParametros.texto(parametros, ParametroSistema.ROL_DISTRIBUIDOR))
                .orElseThrow(() -> new CatalogoIncompleto("No existe el rol de distribuidor."));
        Usuario cuenta = distribuidor.cuenta();
        cuenta.cambiarCredencial(solicitud.datos().credencial, generadorSal.generar());
        cuenta.asignarRol(rolDistribuidor);
        cuenta.activar();
        personas.guardar(distribuidor);
        return new ResultadoCrearPerfil(CodigoCrearPerfil.PERFIL_CREADO,
                MENSAJE_CREADO.formatted(distribuidor.nombreCompleto()));
    }
}
