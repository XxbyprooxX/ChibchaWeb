package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoCrearPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoCrearPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.SolicitudValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.TipoPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.GeneradorSal;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.ParametroSistema;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Persona;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Rol;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.CatalogoIncompleto;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioParametros;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioRoles;

import java.util.Objects;

/**
 * CU-ACC-004 Crear Perfil, guardado ({@code ServicioPerfilCliente.crearPerfil} del modelo v15). Sigue DA-ACC-004
 * desde «¿Correo verificado?» (resultado de ACC-006) → «Guardar credenciales en el almacén Usuario» → «Guardar datos
 * del cliente en el almacén Cliente». Antes de guardar vuelve a incluir ACC-005, como el modelo. La cuenta recibe una
 * sal nueva, el rol del parámetro {@code ROL_CLIENTE} y queda ACTIVA. Cuenta y cliente se guardan en una transacción.
 *
 * @trace CU-ACC-004 DS-ACC-004 DA-ACC-004
 */
public class CrearPerfilCliente {
    static final String MENSAJE_NO_VERIFICADO = "No se creó el perfil porque el correo electrónico no fue verificado.";
    static final String MENSAJE_CREADO = "Su perfil fue creado. Ya puede iniciar sesión con el usuario \"%s\".";

    private final ValidarDatos validarDatos;
    private final EnsambladorPersona ensamblador;
    private final IRepositorioPersonas personas;
    private final IRepositorioRoles roles;
    private final IRepositorioParametros parametros;
    private final GeneradorSal generadorSal;

    public CrearPerfilCliente(ValidarDatos validarDatos, CatalogosPerfil catalogos, IRepositorioPersonas personas,
                              IRepositorioRoles roles, IRepositorioParametros parametros, GeneradorSal generadorSal) {
        this.validarDatos = Objects.requireNonNull(validarDatos, "validarDatos");
        this.ensamblador = new EnsambladorPersona(Objects.requireNonNull(catalogos, "catalogos"), personas);
        this.personas = Objects.requireNonNull(personas, "personas");
        this.roles = Objects.requireNonNull(roles, "roles");
        this.parametros = Objects.requireNonNull(parametros, "parametros");
        this.generadorSal = Objects.requireNonNull(generadorSal, "generadorSal");
    }

    public ResultadoCrearPerfil ejecutar(SolicitudValidacion solicitud, VerificacionEnCurso verificacion) {
        if (solicitud.tipo() != TipoPerfil.CLIENTE) {
            throw new IllegalArgumentException("ACC-004 solo crea perfiles de cliente.");
        }
        if (!correoVerificado(solicitud, verificacion)) {
            // @trace CU-ACC-004/FE-3: «¿Correo verificado?» = No.
            return new ResultadoCrearPerfil(CodigoCrearPerfil.CORREO_NO_VERIFICADO, MENSAJE_NO_VERIFICADO);
        }
        try {
            return guardar(solicitud);
        } catch (ErrorAccesoDatos | CatalogoIncompleto e) {
            // @trace CU-ACC-004/FE-4: «Error al conectar a la base de datos» interrumpe la región.
            return new ResultadoCrearPerfil(CodigoCrearPerfil.ERROR_CONEXION_BD, e.getMessage());
        }
    }

    private static boolean correoVerificado(SolicitudValidacion solicitud, VerificacionEnCurso verificacion) {
        return verificacion != null && verificacion.correoVerificado()
                && verificacion.correo().equalsIgnoreCase(Objects.requireNonNullElse(solicitud.datos().correo, "").trim());
    }

    private ResultadoCrearPerfil guardar(SolicitudValidacion solicitud) {
        ResultadoValidacion validacion = validarDatos.ejecutar(solicitud);
        if (validacion.codigo() == CodigoResultadoValidacion.ERROR_CONEXION_BD) {
            return new ResultadoCrearPerfil(CodigoCrearPerfil.ERROR_CONEXION_BD, validacion.mensaje());
        }
        if (!validacion.valido()) {
            return new ResultadoCrearPerfil(CodigoCrearPerfil.DATOS_NO_VALIDOS, validacion.mensaje());
        }
        Persona cliente = ensamblador.ensamblar(solicitud).persona();
        Rol rolCliente = roles.buscarPorCodigo(LectorParametros.texto(parametros, ParametroSistema.ROL_CLIENTE))
                .orElseThrow(() -> new CatalogoIncompleto("No existe el rol de cliente."));
        Usuario cuenta = cliente.cuenta();
        cuenta.cambiarCredencial(solicitud.datos().credencial, generadorSal.generar());
        cuenta.asignarRol(rolCliente);
        cuenta.activar();
        personas.guardar(cliente);
        return new ResultadoCrearPerfil(CodigoCrearPerfil.PERFIL_CREADO, MENSAJE_CREADO.formatted(cuenta.nombreUsuario()));
    }
}
