package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoCargaInterfaz;

/**
 * Interfaz de la Capa de Servicios del caso de uso CU-ACC-001 Cargar Interfaz.
 * La GUI (controlador) depende solo de ella y {@link ServicioCargarInterfaz} la implementa (plan v16, punto 1).
 *
 * @trace CU-ACC-001 DA-ACC-001
 */
public interface CargarInterfaz {
    ResultadoCargaInterfaz cargarInterfaz();
}
