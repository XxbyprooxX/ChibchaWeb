package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.NotificadorCorreo;

/**
 * Lectura de la bandeja de correo simulada, para que el diálogo de verificación la siga mostrando en la demostración
 * (decisión P3 del plan de ACC-006). El composition root lo conecta con el Gateway de correo simulado.
 *
 * @trace CU-ACC-006
 */
public interface PuertoBandejaCorreo {
    NotificadorCorreo.CorreoEnviado ultimoPara(String correo);
}
