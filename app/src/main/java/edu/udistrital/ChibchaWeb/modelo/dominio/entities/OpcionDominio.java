package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.regex.Pattern;

/**
 * URL candidata dentro de una solicitud de dominio, con su prioridad (parte de {@link SolicitudDominio}). Su validez
 * la decide el registrador externo (DOM-002: «validez simulada»).
 *
 * @trace dominio:OpcionDominio CU-DOM-002
 */
public class OpcionDominio extends EntidadBase {
    /** Formato de la GUI presentada: www.misitio.com.co. */
    private static final Pattern URL = Pattern.compile("^(www\\.)?[a-z0-9]([a-z0-9-]{0,61}[a-z0-9])?(\\.[a-z]{2,})+$");

    private final String url;
    private final int prioridad;
    private Boolean valida;

    public OpcionDominio(Long id, String url, int prioridad, Boolean valida) {
        super(id);
        this.url = Objects.requireNonNullElse(url, "").trim().toLowerCase(Locale.ROOT);
        this.prioridad = prioridad;
        this.valida = valida;
    }

    /** Verifica la estructura de la URL. */
    public boolean validarFormatoUrl() {
        return URL.matcher(url).matches();
    }

    /** Resultado de la validación del registrador ({@code setValida} del modelo). */
    public void registrarValidez(boolean disponible) {
        this.valida = disponible;
    }

    public boolean esValida() {
        return Boolean.TRUE.equals(valida);
    }

    public String url() {
        return url;
    }

    public int prioridad() {
        return prioridad;
    }

    public Optional<Boolean> valida() {
        return Optional.ofNullable(valida);
    }
}
