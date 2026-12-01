package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.regex.Pattern;

/**
 * Cuenta de acceso: SOLO datos de acceso (nombre de usuario, credencial con hash y sal, estado y control de
 * intentos). No navega hacia Persona. RNF-07: la contraseña nunca se guarda en claro; el hash es
 * SHA-256(sal + credencial), el modelo básico aprobado por el equipo.
 *
 * Compone sus tokens de seguridad ({@link TokenSeguridad}, ACC-006).
 *
 * @trace dominio:Usuario CU-ACC-002 CU-ACC-003 CU-ACC-004 CU-ACC-005 CU-ACC-006
 */
public class Usuario extends EntidadBase {
    public static final String MENSAJE_USUARIO =
            "El usuario debe iniciar con una letra y tener entre 4 y 20 caracteres (letras, números, . o _).";
    public static final String MENSAJE_CLAVE =
            "La contraseña debe tener mínimo 8 caracteres, una mayúscula, una minúscula, un número y un símbolo.";
    public static final String MENSAJE_CONFIRMACION = "La confirmación de la contraseña no coincide.";

    private static final Pattern NOMBRE_USUARIO = Pattern.compile("^[a-zA-Z][a-zA-Z0-9._]{3,19}$");
    private static final int LONGITUD_MINIMA_CLAVE = 8;

    private String nombreUsuario;
    private String hashCredencial;
    private String sal;
    private Rol rol;
    private EstadoCuenta estadoCuenta;
    private int intentosFallidos;
    private LocalDateTime fechaUltimoAcceso;
    private final List<TokenSeguridad> tokens = new ArrayList<>();

    /** Cuenta candidata de un formulario de perfil (ACC-005): aún sin credencial guardada ni rol. */
    public Usuario(Long id, String nombreUsuario) {
        super(id);
        this.nombreUsuario = Objects.requireNonNull(nombreUsuario, "nombreUsuario").trim();
        this.hashCredencial = "";
        this.sal = "";
        this.rol = null;
        this.estadoCuenta = EstadoCuenta.PENDIENTE_VERIFICACION;
    }

    /** Cuenta guardada, con su credencial ya convertida en hash y su rol [1]. */
    public Usuario(Long id, String nombreUsuario, String hashCredencial, String sal, Rol rol,
                   EstadoCuenta estadoCuenta, int intentosFallidos, LocalDateTime fechaUltimoAcceso) {
        super(id);
        this.nombreUsuario = Objects.requireNonNull(nombreUsuario, "nombreUsuario").trim();
        this.hashCredencial = Objects.requireNonNull(hashCredencial, "hashCredencial");
        this.sal = Objects.requireNonNull(sal, "sal");
        this.rol = Objects.requireNonNull(rol, "rol");
        this.estadoCuenta = Objects.requireNonNull(estadoCuenta, "estadoCuenta");
        this.intentosFallidos = intentosFallidos;
        this.fechaUltimoAcceso = fechaUltimoAcceso;
    }

    /** Hash de la credencial con la sal de la cuenta (RNF-07). */
    public static String calcularHash(String sal, String credencial) {
        try {
            byte[] resumen = MessageDigest.getInstance("SHA-256")
                    .digest((sal + credencial).getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(resumen);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 no disponible en la JVM", e);
        }
    }

    public boolean verificarCredencial(String credencial) {
        return credencial != null && MessageDigest.isEqual(
                hashCredencial.getBytes(StandardCharsets.UTF_8),
                calcularHash(sal, credencial).getBytes(StandardCharsets.UTF_8));
    }

    /** El estado de la cuenta permite iniciar sesión. */
    public boolean estaHabilitado() {
        return estadoCuenta == EstadoCuenta.ACTIVA;
    }

    public void registrarIntentoFallido() {
        intentosFallidos++;
    }

    public boolean superaMaximoIntentos(int maximo) {
        return intentosFallidos >= maximo;
    }

    public int intentosRestantes(int maximo) {
        return Math.max(0, maximo - intentosFallidos);
    }

    public void reiniciarIntentos() {
        intentosFallidos = 0;
    }

    public void bloquear() {
        estadoCuenta = EstadoCuenta.BLOQUEADA;
    }

    /** Acceso exitoso: reinicia los intentos y guarda la fecha. */
    public void registrarAcceso(LocalDateTime fecha) {
        reiniciarIntentos();
        fechaUltimoAcceso = Objects.requireNonNull(fecha, "fecha");
    }

    /**
     * Nueva credencial con una sal nueva (RNF-07; {@code cambiarCredencial} del modelo). La sal la genera quien llama
     * (puerto inyectado) para que el dominio no dependa de la aleatoriedad. La contraseña en claro no se guarda.
     */
    public void cambiarCredencial(String nuevaCredencial, String nuevaSal) {
        this.sal = Objects.requireNonNull(nuevaSal, "sal");
        this.hashCredencial = calcularHash(nuevaSal, Objects.requireNonNull(nuevaCredencial, "credencial"));
    }

    /** Rol de la cuenta nueva (asociación Usuario → Rol [1]; {@code registrarCuenta} de ACC-004). */
    public void asignarRol(Rol nuevoRol) {
        this.rol = Objects.requireNonNull(nuevoRol, "rol");
    }

    /** CLI-002 (U1 = a): el cliente cambia su nombre de usuario; ACC-005 ya comprobó que es válido y no está usado. */
    public void cambiarNombreUsuario(String nuevoNombre) {
        this.nombreUsuario = Objects.requireNonNull(nuevoNombre, "nombreUsuario").trim();
    }

    /**
     * Eliminación lógica del perfil (CLI-003, decisión U3 = a): la cuenta queda INACTIVA, no puede iniciar sesión ni
     * recuperar la contraseña.
     */
    public void desactivar() {
        estadoCuenta = EstadoCuenta.INACTIVA;
    }

    /** Correo verificado (ACC-006): la cuenta queda ACTIVA. */
    public void activar() {
        estadoCuenta = EstadoCuenta.ACTIVA;
    }

    /**
     * Crea un token propio de la cuenta. Si ya hay uno vigente del mismo tipo, le asigna el código nuevo y conserva sus
     * envíos e intentos (reenvío de ACC-006): la cuenta tiene un solo token en curso por tipo.
     */
    public TokenSeguridad emitirToken(TipoToken tipo, String codigoHash, LocalDateTime emision, int vigenciaMinutos) {
        removerTokensVencidos(emision);
        Optional<TokenSeguridad> vigente = buscarTokenVigente(tipo, emision);
        if (vigente.isPresent()) {
            vigente.get().renovarCodigo(codigoHash, emision, vigenciaMinutos);
            return vigente.get();
        }
        TokenSeguridad nuevo = new TokenSeguridad(null, tipo, codigoHash, emision, vigenciaMinutos);
        tokens.add(nuevo);
        return nuevo;
    }

    public Optional<TokenSeguridad> buscarTokenVigente(TipoToken tipo, LocalDateTime fecha) {
        return tokens.stream().filter(t -> t.esDeTipo(tipo) && t.estaVigente(fecha)).findFirst();
    }

    /** Token guardado en la base que vuelve a formar parte de la cuenta (reconstitución, ACC-003). */
    public void restaurarToken(TokenSeguridad token) {
        tokens.add(Objects.requireNonNull(token, "token"));
    }

    /** Tokens de la cuenta, para que el Repository los guarde. */
    public List<TokenSeguridad> tokens() {
        return List.copyOf(tokens);
    }

    /** Quita de la composición los tokens vencidos o usados a la fecha. */
    public void removerTokensVencidos(LocalDateTime fecha) {
        tokens.removeIf(t -> !t.estaVigente(fecha));
    }

    public static boolean esNombreUsuarioValido(String nombreUsuario) {
        return nombreUsuario != null && NOMBRE_USUARIO.matcher(nombreUsuario.trim()).matches();
    }

    /** Contraseña segura: mínimo 8 caracteres con mayúscula, minúscula, número y símbolo. */
    public static boolean esCredencialSegura(String credencial) {
        return credencial != null && credencial.length() >= LONGITUD_MINIMA_CLAVE
                && credencial.chars().anyMatch(Character::isUpperCase)
                && credencial.chars().anyMatch(Character::isLowerCase)
                && credencial.chars().anyMatch(Character::isDigit)
                && credencial.chars().anyMatch(c -> !Character.isLetterOrDigit(c));
    }

    public boolean tieneNombreUsuario(String otro) {
        return otro != null && nombreUsuario.equalsIgnoreCase(otro.trim());
    }

    public boolean mismoHashQue(Usuario otro) {
        return hashCredencial.equals(otro.hashCredencial);
    }

    public String nombreUsuario() {
        return nombreUsuario;
    }

    public Optional<Rol> rol() {
        return Optional.ofNullable(rol);
    }

    public EstadoCuenta estadoCuenta() {
        return estadoCuenta;
    }

    public int intentosFallidos() {
        return intentosFallidos;
    }

    public Optional<LocalDateTime> fechaUltimoAcceso() {
        return Optional.ofNullable(fechaUltimoAcceso);
    }

    /** Datos para que el Repository guarde la cuenta (hash y sal nunca salen hacia la GUI). */
    public String hashCredencial() {
        return hashCredencial;
    }

    public String sal() {
        return sal;
    }
}
