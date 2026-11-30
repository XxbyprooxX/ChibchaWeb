package edu.udistrital.ChibchaWeb.presentation.simulado.servicio;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.HexFormat;

public final class Seguridad {
    private static final SecureRandom ALEATORIO = new SecureRandom();

    private Seguridad() {
    }

    public static String hash(String texto) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            return HexFormat.of().formatHex(md.digest(texto.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 no disponible", e);
        }
    }

    public static String codigoNumerico(int digitos) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < digitos; i++) {
            sb.append(ALEATORIO.nextInt(10));
        }
        return sb.toString();
    }

    public static String codigoAlfanumerico(int longitud) {
        String base = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < longitud; i++) {
            sb.append(base.charAt(ALEATORIO.nextInt(base.length())));
        }
        return sb.toString();
    }

    public static double aleatorio() {
        return ALEATORIO.nextDouble();
    }
}
