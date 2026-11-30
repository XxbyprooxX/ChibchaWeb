package edu.udistrital.ChibchaWeb.modelo.servicios.ports;

/**
 * Genera el código de verificación de 6 dígitos (DA-ACC-006 «Generar Código de Verificación»). Se inyecta para que la
 * aleatoriedad no viva en los casos de uso y las pruebas sean deterministas (CLAUDE.md 5.5).
 *
 * @trace CU-ACC-006
 */
public interface GeneradorCodigo {
    String generar();
}
