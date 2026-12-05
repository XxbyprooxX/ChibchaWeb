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
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.GeneradorSal;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.INotificador;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.Reloj;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;

/**
 * CU-ACC-003 Recuperar Contraseña ({@code ServicioAutenticacion.solicitarRecuperacion} y {@code restablecerCredencial}
 * del modelo v15). Implementa {@link RecuperarContrasena} con sus dos pasos de sistema:
 * <ol>
 *   <li>{@link #solicitarRecuperacion}: «Buscar cuenta asociada» → «¿Cuenta encontrada?» → «Generar enlace de
 *   recuperación» → «Enviar enlace al correo registrado». El enlace es un {@link TokenSeguridad} de tipo
 *   RECUPERACION_CREDENCIAL que se guarda en la cuenta (solo su hash, decisión R2 = a) y vence según
 *   {@code VIGENCIA_TOKEN_MINUTOS}.</li>
 *   <li>{@link #restablecerCredencial}: tras «Abrir el enlace», «Ingresar nueva contraseña», «Confirmar nueva
 *   contraseña» y «Guardar» viene «Actualizar contraseña en el almacén Usuario». Por la decisión R1 = a, antes exige
 *   que la confirmación coincida y que la clave sea segura; al guardar, reinicia los intentos y activa la cuenta si
 *   estaba bloqueada.</li>
 * </ol>
 *
 * @trace CU-ACC-003 DA-ACC-003
 */
public class ServicioRecuperarContrasena implements RecuperarContrasena {
    static final String MENSAJE_NO_ENCONTRADA = "No se encontró una cuenta asociada a \"%s\".";
    static final String MENSAJE_CONFIRMACION = "La confirmación no coincide con la nueva contraseña.";
    static final String MENSAJE_ENLACE = "El enlace de recuperación no es válido o ya fue utilizado.";

    private final IRepositorioUsuarios usuarios;
    private final IRepositorioPersonas personas;
    private final IRepositorioParametros parametros;
    private final Reloj reloj;
    private final GeneradorCodigo generador;
    private final INotificador notificador;
    private final GeneradorSal generadorSal;

    public ServicioRecuperarContrasena(IRepositorioUsuarios usuarios, IRepositorioPersonas personas,
                                       IRepositorioParametros parametros, Reloj reloj, GeneradorCodigo generador,
                                       INotificador notificador, GeneradorSal generadorSal) {
        this.usuarios = Objects.requireNonNull(usuarios, "usuarios");
        this.personas = Objects.requireNonNull(personas, "personas");
        this.parametros = Objects.requireNonNull(parametros, "parametros");
        this.reloj = Objects.requireNonNull(reloj, "reloj");
        this.generador = Objects.requireNonNull(generador, "generador");
        this.notificador = Objects.requireNonNull(notificador, "notificador");
        this.generadorSal = Objects.requireNonNull(generadorSal, "generadorSal");
    }

    @Override
    public ResultadoRecuperacion solicitarRecuperacion(String correoOUsuario) {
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
                .filter(ServicioRecuperarContrasena::puedeRecuperar);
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

    @Override
    public ResultadoRecuperacion restablecerCredencial(String nombreUsuario, String codigo, String nueva, String confirmacion) {
        if (!Objects.equals(nueva, confirmacion)) {
            // @trace CU-ACC-003/FE-5 (R1 = a): la confirmación debe coincidir (restablecerCredencial del modelo).
            return ResultadoRecuperacion.de(CodigoRecuperacion.DATOS_NO_VALIDOS, MENSAJE_CONFIRMACION);
        }
        if (!Usuario.esCredencialSegura(nueva)) {
            // @trace CU-ACC-003/FE-5 (R1 = a): misma regla de clave segura que ACC-005.
            return ResultadoRecuperacion.de(CodigoRecuperacion.DATOS_NO_VALIDOS, Usuario.MENSAJE_CLAVE);
        }
        try {
            return actualizar(nombreUsuario, codigo, nueva);
        } catch (ErrorAccesoDatos e) {
            // @trace CU-ACC-003/FE-3: «Error al conectar a la base de datos».
            return ResultadoRecuperacion.de(CodigoRecuperacion.ERROR_CONEXION_BD, e.getMessage());
        }
    }

    private ResultadoRecuperacion actualizar(String nombreUsuario, String codigo, String nueva) {
        Optional<Usuario> encontrada = usuarios.buscarPorNombreUsuario(Objects.requireNonNullElse(nombreUsuario, ""));
        Optional<TokenSeguridad> enlace = encontrada
                .flatMap(c -> c.buscarTokenVigente(TipoToken.RECUPERACION_CREDENCIAL, reloj.ahora()))
                .filter(t -> t.coincide(codigo));
        if (enlace.isEmpty()) {
            // @trace CU-ACC-003/FE-4: enlace inexistente, vencido o ya usado.
            return ResultadoRecuperacion.de(CodigoRecuperacion.ENLACE_NO_VALIDO, MENSAJE_ENLACE);
        }
        Usuario cuenta = encontrada.get();
        cuenta.cambiarCredencial(nueva, generadorSal.generar());
        enlace.get().marcarUsado();
        cuenta.reiniciarIntentos();
        if (cuenta.estadoCuenta() == EstadoCuenta.BLOQUEADA) {
            // @trace CU-ACC-003/FA-1 (R1 = a): la cuenta bloqueada por ACC-002 queda activa.
            cuenta.activar();
        }
        usuarios.guardar(cuenta);
        return new ResultadoRecuperacion(CodigoRecuperacion.CLAVE_ACTUALIZADA, "", cuenta.nombreUsuario(), "");
    }
}
