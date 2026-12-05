package edu.udistrital.ChibchaWeb.modelo.servicios.integracion;

import edu.udistrital.ChibchaWeb.modelo.servicios.ports.GeneradorCodigo;

import java.security.SecureRandom;

/**
 * Código de verificación de 6 dígitos con un generador criptográfico (DA-ACC-006 «Generar Código de Verificación»).
 *
 * @trace CU-ACC-006
 */
public class GeneradorCodigoAleatorio implements GeneradorCodigo {
    private static final int LIMITE = 1_000_000;
    private final SecureRandom aleatorio = new SecureRandom();

    @Override
    public String generar() {
        return "%06d".formatted(aleatorio.nextInt(LIMITE));
    }
}
