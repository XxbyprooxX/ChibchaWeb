package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Token de seguridad de una cuenta (parte de {@link Usuario}, composición): el código de verificación del correo de
 * ACC-006. Solo guarda el hash del código; cuenta los envíos (máximo parametrizado) y, por la decisión P2 del plan de
 * ACC-006, los intentos fallidos de verificación (DS-ACC-006; atributo nuevo para la v16 del modelo).
 *
 * @trace dominio:TokenSeguridad CU-ACC-006 CU-ACC-003
 */
public class TokenSeguridad extends EntidadBase {
    private final TipoToken tipo;
    private String codigoHash;
    private LocalDateTime fechaEmision;
    private LocalDateTime fechaExpiracion;
    private boolean usado;
    private int enviosRealizados;
    private int intentosFallidos;

    TokenSeguridad(Long id, TipoToken tipo, String codigoHash, LocalDateTime fechaEmision, int vigenciaMinutos) {
        super(id);
        this.tipo = Objects.requireNonNull(tipo, "tipo");
        asignarCodigo(codigoHash, fechaEmision, vigenciaMinutos);
    }

    /** Reconstitución desde la base de datos (ACC-003: el enlace de recuperación se guarda, decisión R2 = a). */
    public TokenSeguridad(Long id, TipoToken tipo, String codigoHash, LocalDateTime fechaEmision,
                          LocalDateTime fechaExpiracion, boolean usado, int enviosRealizados, int intentosFallidos) {
        super(id);
        this.tipo = Objects.requireNonNull(tipo, "tipo");
        this.codigoHash = Objects.requireNonNull(codigoHash, "codigoHash");
        this.fechaEmision = Objects.requireNonNull(fechaEmision, "fechaEmision");
        this.fechaExpiracion = Objects.requireNonNull(fechaExpiracion, "fechaExpiracion");
        this.usado = usado;
        this.enviosRealizados = enviosRealizados;
        this.intentosFallidos = intentosFallidos;
    }

    /** Hash del código enviado: el código en claro no se guarda (RNF-07, como la credencial). */
    public static String hashDe(String codigo) {
        return Usuario.calcularHash("", codigo);
    }

    /** No usado y antes de su expiración. */
    public boolean estaVigente(LocalDateTime fecha) {
        return !usado && fecha.isBefore(fechaExpiracion);
    }

    /** Compara el hash del código recibido con {@code codigoHash}. */
    public boolean coincide(String codigo) {
        return codigo != null && MessageDigest.isEqual(codigoHash.getBytes(StandardCharsets.UTF_8),
                hashDe(codigo.trim()).getBytes(StandardCharsets.UTF_8));
    }

    public void marcarUsado() {
        usado = true;
    }

    public void registrarEnvio() {
        enviosRealizados++;
    }

    public boolean superaMaximoEnvios(int maximo) {
        return enviosRealizados >= maximo;
    }

    /** Decisión P2 (ACC-006): intento fallido de verificación del código. */
    public void registrarIntentoFallido() {
        intentosFallidos++;
    }

    public boolean superaMaximoIntentos(int maximo) {
        return intentosFallidos >= maximo;
    }

    public int intentosRestantes(int maximo) {
        return Math.max(0, maximo - intentosFallidos);
    }

    boolean esDeTipo(TipoToken otro) {
        return tipo == otro;
    }

    /** Reenvío (DA-ACC-006 «Reenviar código» → «Generar código»): código y vigencia nuevos, mismos contadores. */
    void renovarCodigo(String nuevoHash, LocalDateTime emision, int vigenciaMinutos) {
        asignarCodigo(nuevoHash, emision, vigenciaMinutos);
    }

    private void asignarCodigo(String nuevoHash, LocalDateTime emision, int vigenciaMinutos) {
        this.codigoHash = Objects.requireNonNull(nuevoHash, "codigoHash");
        this.fechaEmision = Objects.requireNonNull(emision, "fechaEmision");
        this.fechaExpiracion = emision.plusMinutes(vigenciaMinutos);
    }

    public TipoToken tipo() {
        return tipo;
    }

    public String codigoHash() {
        return codigoHash;
    }

    public LocalDateTime fechaEmision() {
        return fechaEmision;
    }

    public LocalDateTime fechaExpiracion() {
        return fechaExpiracion;
    }

    public boolean usado() {
        return usado;
    }

    public int enviosRealizados() {
        return enviosRealizados;
    }

    public int intentosFallidos() {
        return intentosFallidos;
    }
}
