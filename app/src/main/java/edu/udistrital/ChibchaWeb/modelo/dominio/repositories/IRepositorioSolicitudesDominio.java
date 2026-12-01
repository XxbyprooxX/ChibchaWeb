package edu.udistrital.ChibchaWeb.modelo.dominio.repositories;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.SolicitudDominio;

/**
 * Repository de las solicitudes de dominio (modelo v15: {@code repositorioSolicitudesDominio}).
 *
 * @trace dominio:IRepositorioSolicitudesDominio CU-DOM-002
 */
public interface IRepositorioSolicitudesDominio {
    /**
     * Guarda la solicitud con sus opciones y el XML enviado y, si quedó REGISTRADA, el dominio en el almacén
     * Cliente, todo en una transacción.
     */
    void guardar(SolicitudDominio solicitud);
}
