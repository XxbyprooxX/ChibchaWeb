package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.SolicitudValidacion;

/**
 * Interfaz de la Capa de Servicios del caso de uso CU-ACC-005 Validar Datos («include» de ACC-004, CLI-002, EMP-002,
 * EMP-003, DIST-002 y DIST-003). Los controladores y los servicios que lo incluyen dependen solo de ella;
 * {@link ServicioValidarDatos} la implementa (plan v16, punto 1).
 *
 * @trace CU-ACC-005 DS-ACC-005 DA-ACC-005
 */
public interface ValidarDatos {
    /** Valida estructura, unicidad y, si es Cliente, la tarjeta. */
    ResultadoValidacion validarDatos(SolicitudValidacion solicitud);

    /** «Verificar datos de la Tarjeta de Crédito»; PAG-002 la usa antes de cobrar. */
    ResultadoValidacion verificarTarjeta(TarjetaCredito tarjeta, String codigoSeguridad);
}
