package edu.udistrital.ChibchaWeb.modelo.servicios.integracion;

import edu.udistrital.ChibchaWeb.modelo.servicios.ports.GeneradorSal;

import java.security.SecureRandom;
import java.util.HexFormat;

/**
 * Sal aleatoria de 16 bytes (32 caracteres hexadecimales) con un generador criptográfico (RNF-07).
 *
 * @trace CU-ACC-004 RNF-07
 */
public class GeneradorSalAleatoria implements GeneradorSal {
    private static final int BYTES = 16;
    private final SecureRandom aleatorio = new SecureRandom();

    @Override
    public String generar() {
        byte[] sal = new byte[BYTES];
        aleatorio.nextBytes(sal);
        return HexFormat.of().formatHex(sal);
    }
}
