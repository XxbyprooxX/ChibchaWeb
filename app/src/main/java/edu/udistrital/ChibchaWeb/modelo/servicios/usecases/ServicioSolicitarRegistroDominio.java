package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Dominio;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.OpcionDominio;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.SolicitudDominio;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TipoSolicitudDominio;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioSolicitudesDominio;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoSolicitudDominio;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoSolicitudDominio.Codigo;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.ErrorRed;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.IGeneradorXml;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.IRegistradorDominios;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.Reloj;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * CU-DOM-002 Solicitar Registro de Dominio ({@code ServicioDominios.solicitarRegistro} del modelo v15). Implementa
 * {@link SolicitarRegistroDominio} y sigue DA-DOM-002:
 * <ol>
 *   <li>{@link #validarSolicitud}: «Capturar datos» → «Validar información» → «¿Datos válidos?». Las reglas son del
 *   dominio ({@link SolicitudDominio#erroresDeValidacion()}); aquí solo se arma la solicitud para preguntarle.</li>
 *   <li>{@link #solicitarRegistro}: «Generar archivo XML» → «Enviar archivo XML al registrador» y, con el evento «El
 *   registrador registra el dominio», «Guardar dominio registrado en el almacén Cliente». La disponibilidad de cada
 *   opción la verifica el registrador (Adapter); se registra la primera disponible por orden de prioridad (S1).</li>
 * </ol>
 *
 * @trace CU-DOM-002 DA-DOM-002
 */
public class ServicioSolicitarRegistroDominio implements SolicitarRegistroDominio {
    static final String MENSAJE_SIN_CLIENTE = "Solo un cliente puede solicitar el registro de un dominio.";
    static final String MENSAJE_SIN_DISPONIBLES = "Ninguna de las opciones estaba disponible en el registrador.";
    static final String MENSAJE_REGISTRADO = "El registrador asignó el dominio %s.";
    private static final int ANIOS_DE_REGISTRO = 1;

    private final IRepositorioUsuarios usuarios;
    private final IRepositorioPersonas personas;
    private final IRepositorioSolicitudesDominio solicitudes;
    private final IRegistradorDominios registrador;
    private final IGeneradorXml generadorXml;
    private final Reloj reloj;

    public ServicioSolicitarRegistroDominio(IRepositorioUsuarios usuarios, IRepositorioPersonas personas,
                                    IRepositorioSolicitudesDominio solicitudes, IRegistradorDominios registrador,
                                             IGeneradorXml generadorXml, Reloj reloj) {
        this.usuarios = Objects.requireNonNull(usuarios, "usuarios");
        this.personas = Objects.requireNonNull(personas, "personas");
        this.solicitudes = Objects.requireNonNull(solicitudes, "solicitudes");
        this.registrador = Objects.requireNonNull(registrador, "registrador");
        this.generadorXml = Objects.requireNonNull(generadorXml, "generadorXml");
        this.reloj = Objects.requireNonNull(reloj, "reloj");
    }

    /** @param nombreUsuarioCliente cuenta del cliente en sesión (los ids de la GUI no son los de PostgreSQL) */
    @Override
    public ResultadoSolicitudDominio solicitarRegistro(String nombreUsuarioCliente, String identificacionPropietario,
                                              List<String> urls) {
        try {
            return solicitar(Objects.requireNonNullElse(nombreUsuarioCliente, ""), identificacionPropietario,
                    List.copyOf(urls));
        } catch (ErrorRed e) {
            // @trace CU-DOM-002 (S3): el registrador externo no responde.
            return ResultadoSolicitudDominio.de(Codigo.ERROR_RED, e.getMessage());
        } catch (ErrorAccesoDatos e) {
            // @trace CU-DOM-002/FE-2: «Error al conectar a la base de datos».
            return ResultadoSolicitudDominio.de(Codigo.ERROR_CONEXION_BD, e.getMessage());
        }
    }

    private ResultadoSolicitudDominio solicitar(String nombreUsuario, String identificacion, List<String> urls) {
        Optional<Cliente> cliente = usuarios.buscarPorNombreUsuario(nombreUsuario).flatMap(personas::buscarPorCuenta)
                .filter(Cliente.class::isInstance).map(Cliente.class::cast);
        if (cliente.isEmpty()) {
            return ResultadoSolicitudDominio.de(Codigo.DATOS_NO_VALIDOS, MENSAJE_SIN_CLIENTE);
        }
        SolicitudDominio solicitud = armar(identificacion, urls, cliente.get(), reloj.ahora());
        List<String> errores = solicitud.erroresDeValidacion();
        if (!errores.isEmpty()) {
            // @trace CU-DOM-002/FE-1: «¿Datos válidos?» = No.
            return ResultadoSolicitudDominio.de(Codigo.DATOS_NO_VALIDOS, String.join("\n", errores));
        }
        // Orden de ServicioDominios.solicitarRegistro (modelo v15): disponibilidad → XML → envío → guardar.
        solicitud.opciones().forEach(o -> o.registrarValidez(registrador.verificarDisponibilidad(o.url())));
        String xml = generadorXml.generar(solicitud);
        registrador.enviarSolicitud(xml);
        solicitud.marcarEnviada(xml);
        Optional<OpcionDominio> asignada = solicitud.primeraOpcionValida();
        asignada.ifPresent(o -> solicitud.marcarRegistrada(dominioDe(o)));
        // Una sola transacción: la solicitud y, si se registró, el dominio en el almacén Cliente.
        solicitudes.guardar(solicitud);
        solicitud.dominioRegistrado().ifPresent(cliente.get()::agregarDominio);
        List<Boolean> validas = solicitud.opciones().stream().map(OpcionDominio::esValida).toList();
        return asignada.map(o -> new ResultadoSolicitudDominio(Codigo.DOMINIO_REGISTRADO,
                        MENSAJE_REGISTRADO.formatted(o.url()), xml, o.url(), validas))
                // @trace CU-DOM-002/FA-1 (S1): enviada, pero sin opciones disponibles.
                .orElseGet(() -> new ResultadoSolicitudDominio(Codigo.SOLICITUD_ENVIADA, MENSAJE_SIN_DISPONIBLES, xml,
                        "", validas));
    }

    /** Evento «El registrador registra el dominio»: el dominio asignado, vigente por un año. */
    private Dominio dominioDe(OpcionDominio opcion) {
        return new Dominio(null, opcion.url(), reloj.hoy(), reloj.hoy().plusYears(ANIOS_DE_REGISTRO),
                TipoSolicitudDominio.REGISTRO);
    }

    /** @return los mensajes de error, uno por línea; vacío si los datos son válidos */
    @Override
    public String validarSolicitud(String identificacionPropietario, List<String> urls) {
        return String.join("\n", armar(identificacionPropietario, urls).erroresDeValidacion());
    }

    /** Solicitud de REGISTRO con las URL en orden de prioridad; todavía sin solicitante (solo se valida). */
    private static SolicitudDominio armar(String identificacionPropietario, List<String> urls) {
        return armar(identificacionPropietario, urls, null, LocalDateTime.MIN);
    }

    private static SolicitudDominio armar(String identificacionPropietario, List<String> urls, Cliente solicitante,
                                  LocalDateTime fecha) {
        SolicitudDominio solicitud = new SolicitudDominio(null, TipoSolicitudDominio.REGISTRO, fecha,
                identificacionPropietario, solicitante);
        for (int i = 0; i < urls.size(); i++) {
            solicitud.agregarOpcion(urls.get(i), i + 1);
        }
        return solicitud;
    }
}
