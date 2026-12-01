package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

import java.util.List;
import java.util.Objects;

/**
 * Resultado de DOM-002 con lo que la pantalla muestra: el XML enviado, la URL que asignó el registrador (vacía si
 * ninguna estaba disponible) y la validez de cada opción en orden de prioridad.
 *
 * @trace CU-DOM-002 DA-DOM-002
 */
public record ResultadoSolicitudDominio(Codigo codigo, String mensaje, String contenidoXml, String urlRegistrada,
                                        List<Boolean> opcionesValidas) {
    public enum Codigo {
        /** El registrador registró el dominio (evento «El registrador registra el dominio»). */
        DOMINIO_REGISTRADO,
        /** La solicitud se envió, pero ninguna opción estaba disponible. */
        SOLICITUD_ENVIADA,
        /** «¿Datos válidos?» = No. */
        DATOS_NO_VALIDOS,
        /** El registrador externo no responde (S3). */
        ERROR_RED,
        /** Evento «Error al conectar a la base de datos». */
        ERROR_CONEXION_BD
    }

    public ResultadoSolicitudDominio {
        Objects.requireNonNull(codigo, "codigo");
        mensaje = mensaje == null ? "" : mensaje;
        contenidoXml = contenidoXml == null ? "" : contenidoXml;
        urlRegistrada = urlRegistrada == null ? "" : urlRegistrada;
        opcionesValidas = opcionesValidas == null ? List.of() : List.copyOf(opcionesValidas);
    }

    public static ResultadoSolicitudDominio de(Codigo codigo, String mensaje) {
        return new ResultadoSolicitudDominio(codigo, mensaje, "", "", List.of());
    }
}
