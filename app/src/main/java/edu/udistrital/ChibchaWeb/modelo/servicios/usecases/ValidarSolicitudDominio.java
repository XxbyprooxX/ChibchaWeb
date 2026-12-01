package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.SolicitudDominio;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TipoSolicitudDominio;

import java.time.LocalDateTime;
import java.util.List;

/**
 * CU-DOM-002, pasos «Capturar datos» → «Validar información» → «¿Datos válidos?». Las reglas son del dominio
 * ({@link SolicitudDominio#erroresDeValidacion()}); aquí solo se arma la solicitud para preguntarle.
 *
 * @trace CU-DOM-002 DA-DOM-002
 */
public class ValidarSolicitudDominio {
    /** @return los mensajes de error, uno por línea; vacío si los datos son válidos */
    public String ejecutar(String identificacionPropietario, List<String> urls) {
        return String.join("\n", armar(identificacionPropietario, urls).erroresDeValidacion());
    }

    /** Solicitud de REGISTRO con las URL en orden de prioridad; todavía sin solicitante (solo se valida). */
    static SolicitudDominio armar(String identificacionPropietario, List<String> urls) {
        return armar(identificacionPropietario, urls, null, LocalDateTime.MIN);
    }

    static SolicitudDominio armar(String identificacionPropietario, List<String> urls, Cliente solicitante,
                                  LocalDateTime fecha) {
        SolicitudDominio solicitud = new SolicitudDominio(null, TipoSolicitudDominio.REGISTRO, fecha,
                identificacionPropietario, solicitante);
        for (int i = 0; i < urls.size(); i++) {
            solicitud.agregarOpcion(urls.get(i), i + 1);
        }
        return solicitud;
    }
}
