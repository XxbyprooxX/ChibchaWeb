package edu.udistrital.ChibchaWeb.modelo.servicios.integracion;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.OpcionDominio;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.SolicitudDominio;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.IGeneradorXml;

import java.time.format.DateTimeFormatter;

/**
 * XML de la solicitud con la estructura de la GUI presentada (RF-19): tipo, fecha, proveedor, propietario y
 * opciones con su prioridad.
 *
 * @trace CU-DOM-002 DA-DOM-002 dominio:IGeneradorXml
 */
public class GeneradorXmlSolicitud implements IGeneradorXml {
    static final String PROVEEDOR = "ChibchaWeb S.A.S.";

    @Override
    public String generar(SolicitudDominio s) {
        Cliente cliente = s.solicitante().orElseThrow(() -> new IllegalArgumentException("Solicitud sin cliente."));
        StringBuilder sb = new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        sb.append("<solicitudDominio tipo=\"").append(s.tipo().name()).append("\">\n");
        sb.append("  <fechaSolicitud>").append(DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(s.fechaSolicitud()))
                .append("</fechaSolicitud>\n");
        sb.append("  <proveedor>").append(PROVEEDOR).append("</proveedor>\n");
        sb.append("  <propietario>\n");
        sb.append("    <identificacion>").append(escapar(s.identificacionPropietario())).append("</identificacion>\n");
        sb.append("    <nombre>").append(escapar(cliente.nombreCompleto())).append("</nombre>\n");
        sb.append("    <correo>").append(escapar(cliente.correo())).append("</correo>\n");
        sb.append("  </propietario>\n  <opciones>\n");
        for (OpcionDominio o : s.opciones()) {
            sb.append("    <opcion prioridad=\"").append(o.prioridad()).append("\">").append(escapar(o.url()))
                    .append("</opcion>\n");
        }
        return sb.append("  </opciones>\n</solicitudDominio>\n").toString();
    }

    private static String escapar(String v) {
        return v.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
}
