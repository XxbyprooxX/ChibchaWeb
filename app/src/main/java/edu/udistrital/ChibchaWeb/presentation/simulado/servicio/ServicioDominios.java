package edu.udistrital.ChibchaWeb.presentation.simulado.servicio;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/** DOM-002 Solicitar registro (XML al registrador externo) y DOM-003 Transferir dominio existente. */
public class ServicioDominios implements PuertoSolicitudesDominio, PuertoSolicitarRegistroDominio, PuertoTransferirDominio {
    private static final Pattern URL = Pattern.compile("^(www\\.)?[a-z0-9]([a-z0-9-]{0,61}[a-z0-9])?(\\.[a-z]{2,})+$");
    private final AlmacenDatos almacen = AlmacenDatos.get();

    public static boolean urlValida(String url) {
        return url != null && URL.matcher(url.trim().toLowerCase()).matches();
    }

    public String validarSolicitud(String identificacion, List<String> urls) {
        StringBuilder sb = new StringBuilder();
        if (!identificacion.trim().matches("\\d{6,10}|\\d{9}-\\d")) {
            sb.append("La cédula o NIT del propietario no es válida.\n");
        }
        for (int i = 0; i < urls.size(); i++) {
            if (!urlValida(urls.get(i))) {
                sb.append("La URL de la opción ").append(i + 1).append(" no tiene un formato válido (ej. www.misitio.com.co).\n");
            }
        }
        long distintos = urls.stream().map(u -> u.trim().toLowerCase()).distinct().count();
        if (distintos != urls.size()) {
            sb.append("Las tres opciones de dominio deben ser diferentes.\n");
        }
        return sb.toString().trim();
    }

    public static String generarXml(SolicitudDominio s) {
        DateTimeFormatter iso = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        sb.append("<solicitudDominio id=\"").append(s.getId()).append("\" tipo=\"").append(s.getTipo().name()).append("\">\n");
        sb.append("  <fechaSolicitud>").append(iso.format(s.getFechaSolicitud())).append("</fechaSolicitud>\n");
        sb.append("  <proveedor>ChibchaWeb S.A.S.</proveedor>\n");
        sb.append("  <propietario>\n");
        sb.append("    <identificacion>").append(escapar(s.getIdentificacionPropietario())).append("</identificacion>\n");
        sb.append("    <nombre>").append(escapar(s.getSolicitante().getNombreCompleto())).append("</nombre>\n");
        sb.append("    <correo>").append(escapar(s.getSolicitante().getCorreo())).append("</correo>\n");
        sb.append("  </propietario>\n");
        sb.append("  <opciones>\n");
        for (OpcionDominio o : s.getOpciones()) {
            sb.append("    <opcion prioridad=\"").append(o.getPrioridad()).append("\">")
                    .append(escapar(o.getUrl())).append("</opcion>\n");
        }
        sb.append("  </opciones>\n");
        sb.append("</solicitudDominio>\n");
        return sb.toString();
    }

    private static String escapar(String v) {
        return v.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }

    public SolicitudDominio solicitarRegistro(Cliente cliente, String identificacion, List<String> urls)
            throws ExcepcionBaseDatos, ExcepcionRed {
        almacen.verificarConexion();
        SolicitudDominio s = new SolicitudDominio(almacen.siguienteId(), TipoSolicitudDominio.REGISTRO,
                LocalDateTime.now(), identificacion.trim(), cliente);
        for (int i = 0; i < urls.size(); i++) {
            s.getOpciones().add(new OpcionDominio(urls.get(i).trim().toLowerCase(), i + 1));
        }
        s.setContenidoXml(generarXml(s));
        if (Boolean.getBoolean("chibchaweb.simularErrorRed")) {
            throw new ExcepcionRed("El registrador externo no responde.");
        }
        s.setEstado(EstadoSolicitudDominio.ENVIADA);
        s.setObservacion("Archivo XML enviado al registrador externo.");
        for (OpcionDominio o : s.getOpciones()) {
            o.setValida(Seguridad.aleatorio() > 0.3);
        }
        s.getOpciones().stream().filter(OpcionDominio::isValida).findFirst().ifPresent(o -> {
            s.setEstado(EstadoSolicitudDominio.REGISTRADA);
            s.setObservacion("Registrador asignó el dominio de prioridad " + o.getPrioridad() + ": " + o.getUrl());
            cliente.getDominios().add(new Dominio(o.getUrl(), LocalDate.now(), LocalDate.now().plusYears(1),
                    TipoSolicitudDominio.REGISTRO));
        });
        almacen.solicitudesDominio.add(0, s);
        return s;
    }

    /** Valida con el registrador (simulación aleatoria) y registra la transferencia. */
    public SolicitudDominio transferir(Cliente cliente, String identificacion, String url)
            throws ExcepcionBaseDatos, ExcepcionNegocio {
        if (!identificacion.trim().matches("\\d{6,10}|\\d{9}-\\d")) {
            throw new ExcepcionNegocio("La cédula o NIT no es válida.");
        }
        if (!urlValida(url)) {
            throw new ExcepcionNegocio("La URL del dominio no tiene un formato válido.");
        }
        almacen.verificarConexion();
        SolicitudDominio s = new SolicitudDominio(almacen.siguienteId(), TipoSolicitudDominio.TRANSFERENCIA,
                LocalDateTime.now(), identificacion.trim(), cliente);
        OpcionDominio o = new OpcionDominio(url.trim().toLowerCase(), 1);
        o.setValida(Seguridad.aleatorio() > 0.35);
        s.getOpciones().add(o);
        s.setContenidoXml(generarXml(s));
        if (!o.isValida()) {
            throw new ExcepcionNegocio("El dominio " + o.getUrl() + " no existe en el registrador de dominios.");
        }
        s.setEstado(EstadoSolicitudDominio.REGISTRADA);
        s.setObservacion("Transferencia registrada.");
        cliente.getDominios().add(new Dominio(o.getUrl(), LocalDate.now(), LocalDate.now().plusYears(1),
                TipoSolicitudDominio.TRANSFERENCIA));
        almacen.solicitudesDominio.add(0, s);
        return s;
    }

    public List<SolicitudDominio> solicitudesDe(Cliente c) throws ExcepcionBaseDatos {
        almacen.verificarConexion();
        return almacen.solicitudesDominio.stream().filter(s -> s.getSolicitante() == c).collect(Collectors.toList());
    }
}
