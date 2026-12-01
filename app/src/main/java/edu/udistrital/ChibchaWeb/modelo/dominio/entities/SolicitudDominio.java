package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.regex.Pattern;

/**
 * Solicitud de registro de un dominio nuevo (1 a 3 URL en orden de preferencia, DOM-002) o de transferencia (una URL,
 * DOM-003), con la identificación del propietario. Guarda el XML enviado al registrador (RF-19). Compone sus
 * {@link OpcionDominio}.
 *
 * @trace dominio:SolicitudDominio CU-DOM-002
 */
public class SolicitudDominio extends EntidadBase {
    public static final String MENSAJE_IDENTIFICACION = "La cédula o NIT del propietario no es válida.";
    public static final String MENSAJE_CANTIDAD = "Ingrese entre una y tres opciones de dominio.";
    public static final String MENSAJE_URL = "La URL de la opción %d no tiene un formato válido (ej. www.misitio.com.co).";
    public static final String MENSAJE_DISTINTAS = "Las tres opciones de dominio deben ser diferentes.";

    private static final int MAXIMO_OPCIONES_REGISTRO = 3;
    /** Cédula (6 a 10 dígitos) o NIT con dígito de verificación, como en la GUI presentada (S2). */
    private static final Pattern IDENTIFICACION = Pattern.compile("\\d{6,10}|\\d{9}-\\d");

    private final TipoSolicitudDominio tipo;
    private final LocalDateTime fechaSolicitud;
    private final String identificacionPropietario;
    private final Cliente solicitante;
    private final List<OpcionDominio> opciones = new ArrayList<>();
    private EstadoSolicitudDominio estado;
    private String contenidoXml;
    private Dominio dominioRegistrado;

    /**
     * @param solicitante cliente que la pide; {@code null} solo mientras se capturan y validan los datos (DA-DOM-002
     *                    «Validar información»), antes de enviarla
     */
    public SolicitudDominio(Long id, TipoSolicitudDominio tipo, LocalDateTime fechaSolicitud,
                            String identificacionPropietario, Cliente solicitante) {
        super(id);
        this.tipo = Objects.requireNonNull(tipo, "tipo");
        this.fechaSolicitud = Objects.requireNonNull(fechaSolicitud, "fechaSolicitud");
        this.identificacionPropietario = Objects.requireNonNullElse(identificacionPropietario, "").trim();
        this.solicitante = solicitante;
        this.estado = EstadoSolicitudDominio.PENDIENTE;
    }

    /** Agrega una URL candidata a su composición. */
    public void agregarOpcion(String url, int prioridad) {
        opciones.add(new OpcionDominio(null, url, prioridad, null));
    }

    /** REGISTRO: entre 1 y 3 opciones; TRANSFERENCIA: exactamente 1. */
    public boolean validarCantidadOpciones() {
        return esTransferencia() ? opciones.size() == 1
                : !opciones.isEmpty() && opciones.size() <= MAXIMO_OPCIONES_REGISTRO;
    }

    /** Regla de la GUI presentada (S2): las opciones no se repiten. */
    public boolean opcionesDistintas() {
        return opciones.stream().map(OpcionDominio::url).distinct().count() == opciones.size();
    }

    /** Regla de la GUI presentada (S2): cédula o NIT con formato válido. */
    public boolean validarIdentificacionPropietario() {
        return IDENTIFICACION.matcher(identificacionPropietario).matches();
    }

    /** DA-DOM-002 «Validar información»: los motivos por los que los datos no son válidos (vacía si lo son). */
    public List<String> erroresDeValidacion() {
        List<String> errores = new ArrayList<>();
        if (!validarIdentificacionPropietario()) {
            errores.add(MENSAJE_IDENTIFICACION);
        }
        if (!validarCantidadOpciones()) {
            errores.add(MENSAJE_CANTIDAD);
        }
        opciones.stream().filter(o -> !o.validarFormatoUrl())
                .forEach(o -> errores.add(MENSAJE_URL.formatted(o.prioridad())));
        if (!opcionesDistintas()) {
            errores.add(MENSAJE_DISTINTAS);
        }
        return errores;
    }

    /** Guarda el XML y cambia el estado a ENVIADA. */
    public void marcarEnviada(String xml) {
        if (solicitante == null) {
            throw new IllegalStateException("Una solicitud sin cliente no se envía al registrador.");
        }
        this.contenidoXml = Objects.requireNonNull(xml, "contenidoXml");
        this.estado = EstadoSolicitudDominio.ENVIADA;
    }

    /**
     * Evento «El registrador registra el dominio»: la solicitud queda REGISTRADA con el dominio asignado, que se guarda
     * con ella en el almacén Cliente ({@code marcarRegistrada(url)} del modelo, AD4).
     */
    public void marcarRegistrada(Dominio dominio) {
        this.dominioRegistrado = Objects.requireNonNull(dominio, "dominio");
        this.estado = EstadoSolicitudDominio.REGISTRADA;
    }

    public Optional<Dominio> dominioRegistrado() {
        return Optional.ofNullable(dominioRegistrado);
    }

    public void marcarRechazada() {
        this.estado = EstadoSolicitudDominio.RECHAZADA;
    }

    public boolean esTransferencia() {
        return tipo == TipoSolicitudDominio.TRANSFERENCIA;
    }

    /** La opción de mayor prioridad que el registrador dio por válida. */
    public Optional<OpcionDominio> primeraOpcionValida() {
        return opciones.stream().filter(OpcionDominio::esValida).findFirst();
    }

    public TipoSolicitudDominio tipo() {
        return tipo;
    }

    public LocalDateTime fechaSolicitud() {
        return fechaSolicitud;
    }

    public String identificacionPropietario() {
        return identificacionPropietario;
    }

    public Optional<Cliente> solicitante() {
        return Optional.ofNullable(solicitante);
    }

    public List<OpcionDominio> opciones() {
        return List.copyOf(opciones);
    }

    public EstadoSolicitudDominio estado() {
        return estado;
    }

    public Optional<String> contenidoXml() {
        return Optional.ofNullable(contenidoXml);
    }
}
