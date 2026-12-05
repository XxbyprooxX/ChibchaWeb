package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoSolicitudDominio;

import java.util.List;

/**
 * Interfaz de la Capa de Servicios del caso de uso CU-DOM-002 Solicitar Registro de Dominio, con una operación por
 * paso de sistema. La GUI (controlador) depende solo de ella y {@link ServicioSolicitarRegistroDominio} la implementa
 * (plan v16, punto 1).
 *
 * @trace CU-DOM-002 DA-DOM-002
 */
public interface SolicitarRegistroDominio {
    /** @return los mensajes de error, uno por línea; vacío si los datos son válidos */
    String validarSolicitud(String identificacionPropietario, List<String> urls);

    /** Envía la solicitud al registrador y guarda el dominio asignado. */
    ResultadoSolicitudDominio solicitarRegistro(String nombreUsuarioCliente, String identificacionPropietario,
                                                List<String> urls);
}
