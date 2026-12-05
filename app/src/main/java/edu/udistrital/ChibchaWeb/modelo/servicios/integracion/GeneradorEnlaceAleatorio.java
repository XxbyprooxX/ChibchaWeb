package edu.udistrital.ChibchaWeb.modelo.servicios.integracion;

import edu.udistrital.ChibchaWeb.modelo.servicios.ports.GeneradorCodigo;

import java.security.SecureRandom;
import java.util.Base64;

/**
 * Código del enlace de recuperación (DA-ACC-003 «Generar enlace de recuperación»): 32 bytes de un generador
 * criptográfico en Base64 para URL. A diferencia del código de 6 dígitos de ACC-006, que el usuario escribe, el enlace
 * no se teclea, así que puede ser largo y no se puede adivinar probando valores.
 *
 * @trace CU-ACC-003
 */
public class GeneradorEnlaceAleatorio implements GeneradorCodigo {
    private static final int BYTES = 32;
    private final SecureRandom aleatorio = new SecureRandom();

    @Override
    public String generar() {
        byte[] bytes = new byte[BYTES];
        aleatorio.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }
}
