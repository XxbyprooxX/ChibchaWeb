package edu.udistrital.ChibchaWeb.application.usecases;

import edu.udistrital.ChibchaWeb.application.dto.CodigoInicioSesion;
import edu.udistrital.ChibchaWeb.application.dto.DatosSesion;
import edu.udistrital.ChibchaWeb.application.dto.ModuloHabilitado;
import edu.udistrital.ChibchaWeb.application.dto.ResultadoInicioSesion;
import edu.udistrital.ChibchaWeb.application.ports.Reloj;
import edu.udistrital.ChibchaWeb.domain.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.domain.entities.ParametroSistema;
import edu.udistrital.ChibchaWeb.domain.entities.Persona;
import edu.udistrital.ChibchaWeb.domain.entities.Rol;
import edu.udistrital.ChibchaWeb.domain.entities.Sesion;
import edu.udistrital.ChibchaWeb.domain.entities.Usuario;
import edu.udistrital.ChibchaWeb.domain.exceptions.CatalogoIncompleto;
import edu.udistrital.ChibchaWeb.domain.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.domain.repositories.IRepositorioParametros;
import edu.udistrital.ChibchaWeb.domain.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.domain.repositories.IRepositorioUsuarios;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;

/**
 * CU-ACC-002 Iniciar Sesión ({@code ServicioAutenticacion.iniciarSesion} y {@code cargarInterfaz} del modelo v15).
 * Servicio de la Capa de Servicios (Fowler, Service Layer): obtiene la cuenta por su Repository, delega en
 * {@link Usuario} la verificación de la credencial con sal (RNF-07) y el control de intentos, guarda el resultado y,
 * si la credencial es válida, abre la {@link Sesion} y devuelve los módulos que el {@link Rol} habilita (Composite).
 *
 * @trace CU-ACC-002 DS-ACC-002 DA-ACC-002
 */
public class IniciarSesion {
    static final String MENSAJE_INCORRECTAS = "Usuario o contraseña incorrectos.";
    static final String MENSAJE_INTENTOS_RESTANTES = "Usuario o contraseña incorrectos. Intentos restantes: ";
    static final String MENSAJE_BLOQUEADA = "La cuenta está bloqueada por exceso de intentos fallidos. "
            + "Utilice la opción Recuperar Contraseña.";
    static final String MENSAJE_BLOQUEO = "Se superó el número máximo de intentos. La cuenta ha sido bloqueada.";
    static final String MENSAJE_INACTIVA = "La cuenta se encuentra inactiva.";
    static final String MENSAJE_NO_VERIFICADA = "La cuenta aún no ha verificado su correo electrónico.";

    private final IRepositorioUsuarios usuarios;
    private final IRepositorioPersonas personas;
    private final IRepositorioParametros parametros;
    private final Reloj reloj;

    public IniciarSesion(IRepositorioUsuarios usuarios, IRepositorioPersonas personas, IRepositorioParametros parametros,
                         Reloj reloj) {
        this.usuarios = Objects.requireNonNull(usuarios, "usuarios");
        this.personas = Objects.requireNonNull(personas, "personas");
        this.parametros = Objects.requireNonNull(parametros, "parametros");
        this.reloj = Objects.requireNonNull(reloj, "reloj");
    }

    public ResultadoInicioSesion ejecutar(String nombreUsuario, String credencial) {
        try {
            return autenticar(nombreUsuario == null ? "" : nombreUsuario.trim(), credencial);
        } catch (ErrorAccesoDatos | CatalogoIncompleto e) {
            // @trace CU-ACC-002/FE-2: "Error al conectar a la base de datos" interrumpe la región. Los datos de
            // configuración ausentes en la base (parámetro, rol) se informan por la misma salida (discrepancias.md).
            return ResultadoInicioSesion.rechazo(CodigoInicioSesion.ERROR_CONEXION_BD, e.getMessage());
        }
    }

    /** "Capturar credenciales" → "Validar credenciales" → ¿Credenciales válidas? */
    private ResultadoInicioSesion autenticar(String nombreUsuario, String credencial) {
        Optional<Usuario> encontrada = usuarios.buscarPorNombreUsuario(nombreUsuario);
        if (encontrada.isEmpty()) {
            // @trace CU-ACC-002/FE-1: la cuenta no existe (sin decir cuál dato falló).
            return ResultadoInicioSesion.rechazo(CodigoInicioSesion.CREDENCIALES_INVALIDAS, MENSAJE_INCORRECTAS);
        }
        Usuario cuenta = encontrada.get();
        Optional<ResultadoInicioSesion> rechazoPorEstado = rechazoPorEstado(cuenta.estadoCuenta());
        if (rechazoPorEstado.isPresent()) {
            return rechazoPorEstado.get();
        }
        if (!cuenta.verificarCredencial(credencial)) {
            return registrarIntentoFallido(cuenta);
        }
        return abrirSesion(cuenta);
    }

    /** Ramas break de DS-ACC-002 sobre el estado de la cuenta: no suman intentos. */
    private static Optional<ResultadoInicioSesion> rechazoPorEstado(EstadoCuenta estado) {
        return Optional.ofNullable(switch (estado) {
            case ACTIVA -> null;
            case BLOQUEADA -> ResultadoInicioSesion.rechazo(CodigoInicioSesion.CUENTA_BLOQUEADA, MENSAJE_BLOQUEADA);
            case INACTIVA -> ResultadoInicioSesion.rechazo(CodigoInicioSesion.CUENTA_INACTIVA, MENSAJE_INACTIVA);
            case PENDIENTE_VERIFICACION -> ResultadoInicioSesion.rechazo(CodigoInicioSesion.CUENTA_NO_VERIFICADA,
                    MENSAJE_NO_VERIFICADA);
        });
    }

    /** @trace CU-ACC-002/FE-1: suma un intento y bloquea al llegar al máximo parametrizado (alt de DS-ACC-002). */
    private ResultadoInicioSesion registrarIntentoFallido(Usuario cuenta) {
        int maximo = maximoIntentos();
        cuenta.registrarIntentoFallido();
        boolean llegoAlMaximo = cuenta.superaMaximoIntentos(maximo);
        if (llegoAlMaximo) {
            cuenta.bloquear();
        }
        usuarios.guardar(cuenta);
        return llegoAlMaximo
                ? ResultadoInicioSesion.rechazo(CodigoInicioSesion.CUENTA_BLOQUEADA, MENSAJE_BLOQUEO)
                : ResultadoInicioSesion.rechazo(CodigoInicioSesion.CREDENCIALES_INVALIDAS,
                MENSAJE_INTENTOS_RESTANTES + cuenta.intentosRestantes(maximo));
    }

    /** @trace CU-ACC-002/FP: "Cargar perfil y rol" → "Mostrar ventana principal con los módulos habilitados". */
    private ResultadoInicioSesion abrirSesion(Usuario cuenta) {
        LocalDateTime ahora = reloj.ahora();
        Sesion sesion = new Sesion(cuenta, ahora);
        Rol rol = sesion.usuario().rol().orElseThrow(() -> new CatalogoIncompleto("La cuenta no tiene rol asignado."));
        String nombrePersona = personas.buscarPorCuenta(cuenta).map(Persona::nombreCompleto).orElse(cuenta.nombreUsuario());
        DatosSesion datos = new DatosSesion(cuenta.nombreUsuario(), nombrePersona, rol.codigo(), rol.nombre(),
                rol.obtenerModulosHabilitados().stream()
                        .map(m -> new ModuloHabilitado(m.codigo(), m.nombre(), m.rutaVista(), m.orden())).toList());
        // El acceso se registra al final: si algo de lo anterior falla, no se reinician los intentos (FE-2).
        cuenta.registrarAcceso(ahora);
        usuarios.guardar(cuenta);
        return new ResultadoInicioSesion(CodigoInicioSesion.SESION_INICIADA, "", datos);
    }

    private int maximoIntentos() {
        return parametros.buscarPorCodigo(ParametroSistema.MAX_INTENTOS_SESION).map(ParametroSistema::comoEntero)
                .orElseThrow(() -> new CatalogoIncompleto("Falta el parámetro " + ParametroSistema.MAX_INTENTOS_SESION + "."));
    }
}
