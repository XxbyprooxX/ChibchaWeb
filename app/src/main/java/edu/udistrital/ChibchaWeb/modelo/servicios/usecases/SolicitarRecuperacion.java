package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.ParametroSistema;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Persona;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TipoToken;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TokenSeguridad;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.CatalogoIncompleto;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioParametros;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoRecuperacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoRecuperacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.ErrorRed;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.GeneradorCodigo;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.INotificador;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.Reloj;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;

/**
 * CU-ACC-003, primera parte ({@code ServicioAutenticacion.solicitarRecuperacion} del modelo v15). Sigue «Buscar cuenta
 * asociada» → «¿Cuenta encontrada?» → «Generar enlace de recuperación» → «Enviar enlace al correo registrado». El enlace
 * es un {@link TokenSeguridad} de tipo RECUPERACION_CREDENCIAL que se guarda en la cuenta (solo su hash, decisión
 * R2 = a) y vence según {@code VIGENCIA_TOKEN_MINUTOS}.
 *
 * @trace CU-ACC-003 DA-ACC-003
 */
public class SolicitarRecuperacion {
    /** Dirección del enlace que llega al correo; el código va al final. */
    public static final String ENLACE = "https://chibchaweb.co/recuperar?token=";
    static final String MENSAJE_NO_ENCONTRADA = "No se encontró una cuenta asociada a \"%s\".";

    private final IRepositorioUsuarios usuarios;
    private final IRepositorioPersonas personas;
    private final IRepositorioParametros parametros;
    private final Reloj reloj;
    private final GeneradorCodigo generador;
    private final INotificador notificador;

    public SolicitarRecuperacion(IRepositorioUsuarios usuarios, IRepositorioPersonas personas,
                                 IRepositorioParametros parametros, Reloj reloj, GeneradorCodigo generador,
                                 INotificador notificador) {
        this.usuarios = Objects.requireNonNull(usuarios, "usuarios");
        this.personas = Objects.requireNonNull(personas, "personas");
        this.parametros = Objects.requireNonNull(parametros, "parametros");
        this.reloj = Objects.requireNonNull(reloj, "reloj");
        this.generador = Objects.requireNonNull(generador, "generador");
        this.notificador = Objects.requireNonNull(notificador, "notificador");
    }

    public ResultadoRecuperacion ejecutar(String correoOUsuario) {
        String buscado = correoOUsuario == null ? "" : correoOUsuario.trim();
        try {
            return enviarEnlace(buscado);
        } catch (ErrorRed e) {
            // @trace CU-ACC-003/FE-2: «Error de red al enviar el correo».
            return ResultadoRecuperacion.de(CodigoRecuperacion.ERROR_RED, e.getMessage());
        } catch (ErrorAccesoDatos | CatalogoIncompleto e) {
            // @trace CU-ACC-003/FE-3: «Error al conectar a la base de datos».
            return ResultadoRecuperacion.de(CodigoRecuperacion.ERROR_CONEXION_BD, e.getMessage());
        }
    }

    private ResultadoRecuperacion enviarEnlace(String buscado) {
        Optional<Usuario> encontrada = usuarios.buscarPorNombreUsuario(buscado).or(() -> usuarios.buscarPorCorreo(buscado))
                .filter(SolicitarRecuperacion::puedeRecuperar);
        Optional<String> correo = encontrada.flatMap(personas::buscarPorCuenta).map(Persona::correo);
        if (correo.isEmpty()) {
            // @trace CU-ACC-003/FE-1: «¿Cuenta encontrada?» = No.
            return ResultadoRecuperacion.de(CodigoRecuperacion.CUENTA_NO_ENCONTRADA, MENSAJE_NO_ENCONTRADA.formatted(buscado));
        }
        Usuario cuenta = encontrada.get();
        LocalDateTime ahora = reloj.ahora();
        int vigencia = LectorParametros.entero(parametros, ParametroSistema.VIGENCIA_TOKEN_MINUTOS);
        String codigo = generador.generar();
        cuenta.emitirToken(TipoToken.RECUPERACION_CREDENCIAL, TokenSeguridad.hashDe(codigo), ahora, vigencia);
        usuarios.guardar(cuenta);
        notificador.enviarEnlaceRecuperacion(correo.get(), ENLACE + codigo);
        return new ResultadoRecuperacion(CodigoRecuperacion.ENLACE_ENVIADO, "", cuenta.nombreUsuario(), correo.get());
    }

    /** Habilitada ({@code estaHabilitado}) o bloqueada: la recuperación es la salida que ACC-002 indica (R1 = a). */
    private static boolean puedeRecuperar(Usuario cuenta) {
        return cuenta.estaHabilitado() || cuenta.estadoCuenta() == EstadoCuenta.BLOQUEADA;
    }
}
