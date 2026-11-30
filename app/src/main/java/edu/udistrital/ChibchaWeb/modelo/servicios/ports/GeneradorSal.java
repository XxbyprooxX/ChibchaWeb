package edu.udistrital.ChibchaWeb.modelo.servicios.ports;

/**
 * Genera la sal aleatoria y única de cada cuenta (RNF-07). Se inyecta para que la aleatoriedad no viva en el dominio
 * ni en los casos de uso y las pruebas sean deterministas (CLAUDE.md 5.5).
 *
 * @trace CU-ACC-004 RNF-07
 */
public interface GeneradorSal {
    String generar();
}
