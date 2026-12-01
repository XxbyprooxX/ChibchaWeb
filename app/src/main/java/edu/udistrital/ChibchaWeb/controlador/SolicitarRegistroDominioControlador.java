package edu.udistrital.ChibchaWeb.controlador;

import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoSolicitarRegistroDominio;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Dominio;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.EstadoSolicitudDominio;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.OpcionDominio;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.SolicitudDominio;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.TipoSolicitudDominio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionRed;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoSolicitudDominio;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.SolicitarRegistroDominio;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ValidarSolicitudDominio;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/**
 * Controlador de DOM-002 ({@code SolicitarRegistroDominioPanel}). «Validar información» y el envío al registrador van
 * a la Capa de Servicios; la solicitud y el dominio quedan en PostgreSQL. Después deja la misma solicitud en la copia
 * de la GUI, que es la que muestran el diálogo del XML y «Mis solicitudes» (S4, S5).
 *
 * @trace CU-DOM-002 DA-DOM-002
 */
public class SolicitarRegistroDominioControlador implements PuertoSolicitarRegistroDominio {
    static final String OBSERVACION_ENVIADA = "Archivo XML enviado al registrador externo.";

    private final ValidarSolicitudDominio validar;
    private final SolicitarRegistroDominio solicitar;
    private final AlmacenDatos almacen;

    public SolicitarRegistroDominioControlador(ValidarSolicitudDominio validar, SolicitarRegistroDominio solicitar,
                                               AlmacenDatos almacen) {
        this.validar = Objects.requireNonNull(validar, "validar");
        this.solicitar = Objects.requireNonNull(solicitar, "solicitar");
        this.almacen = Objects.requireNonNull(almacen, "almacen");
    }

    @Override
    public String validarSolicitud(String identificacion, List<String> urls) {
        return validar.ejecutar(identificacion, urls);
    }

    @Override
    public SolicitudDominio solicitarRegistro(Cliente cliente, String identificacion, List<String> urls)
            throws ExcepcionBaseDatos, ExcepcionRed, ExcepcionNegocio {
        ResultadoSolicitudDominio r = solicitar.ejecutar(cliente.getNombreUsuario(), identificacion, urls);
        return switch (r.codigo()) {
            case DOMINIO_REGISTRADO, SOLICITUD_ENVIADA -> reflejarEnLaGui(cliente, identificacion, urls, r);
            case ERROR_RED -> throw new ExcepcionRed(r.mensaje());
            case ERROR_CONEXION_BD -> throw new ExcepcionBaseDatos(r.mensaje());
            // La pantalla valida antes de enviar; llega aquí, sobre todo, si la cuenta no es un cliente en PostgreSQL.
            case DATOS_NO_VALIDOS -> throw new ExcepcionNegocio(r.mensaje());
        };
    }

    private SolicitudDominio reflejarEnLaGui(Cliente cliente, String identificacion, List<String> urls,
                                             ResultadoSolicitudDominio r) {
        SolicitudDominio s = new SolicitudDominio(almacen.siguienteId(), TipoSolicitudDominio.REGISTRO,
                LocalDateTime.now(), identificacion.trim(), cliente);
        for (int i = 0; i < urls.size(); i++) {
            OpcionDominio o = new OpcionDominio(urls.get(i).trim().toLowerCase(Locale.ROOT), i + 1);
            o.setValida(i < r.opcionesValidas().size() && r.opcionesValidas().get(i));
            s.getOpciones().add(o);
        }
        s.setContenidoXml(r.contenidoXml());
        s.setEstado(EstadoSolicitudDominio.ENVIADA);
        s.setObservacion(OBSERVACION_ENVIADA);
        if (r.codigo() == ResultadoSolicitudDominio.Codigo.DOMINIO_REGISTRADO) {
            s.setEstado(EstadoSolicitudDominio.REGISTRADA);
            s.setObservacion(r.mensaje());
            LocalDate hoy = LocalDate.now();
            cliente.getDominios().add(new Dominio(r.urlRegistrada(), hoy, hoy.plusYears(1), TipoSolicitudDominio.REGISTRO));
        }
        almacen.solicitudesDominio.add(0, s);
        return s;
    }
}
