package edu.udistrital.ChibchaWeb.modelo.servicios.ports;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.SolicitudDominio;

/**
 * Genera el archivo XML de una solicitud de dominio (RF-19, DA-DOM-002 «Generar archivo XML»).
 *
 * @trace CU-DOM-002 dominio:IGeneradorXml
 */
public interface IGeneradorXml {
    String generar(SolicitudDominio solicitud);
}
