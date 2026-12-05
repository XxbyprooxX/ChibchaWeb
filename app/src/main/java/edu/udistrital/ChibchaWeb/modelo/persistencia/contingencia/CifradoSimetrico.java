package edu.udistrital.ChibchaWeb.modelo.persistencia.contingencia;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import java.util.Base64;
import java.util.Objects;

/**
 * Pasos comunes de las cuatro estrategias de {@link IAlgoritmoCifrado}: genera un vector de inicialización aleatorio,
 * lo antepone al texto cifrado y codifica el resultado en Base64; al descifrar hace lo inverso. La clave llega en
 * Base64 y cada estrategia toma de ella los bytes que su algoritmo necesita. Cada estrategia concreta indica la
 * transformación del JDK, la longitud de su clave y de su vector, y los parámetros del modo.
 *
 * @trace CU-ACC-004/FE-4
 */
abstract class CifradoSimetrico implements IAlgoritmoCifrado {
    private static final SecureRandom AZAR = new SecureRandom();
    private final String transformacion;
    private final String algoritmoClave;
    private final int bytesClave;
    private final int bytesVector;

    CifradoSimetrico(String transformacion, String algoritmoClave, int bytesClave, int bytesVector) {
        this.transformacion = transformacion;
        this.algoritmoClave = algoritmoClave;
        this.bytesClave = bytesClave;
        this.bytesVector = bytesVector;
    }

    /** Parámetros del modo de operación para ese vector de inicialización. */
    abstract AlgorithmParameterSpec parametros(byte[] vector);

    @Override
    public String cifrar(String textoPlano, String clave) {
        byte[] vector = new byte[bytesVector];
        AZAR.nextBytes(vector);
        byte[] cifrado = aplicar(Cipher.ENCRYPT_MODE, clave, vector,
                Objects.requireNonNull(textoPlano, "textoPlano").getBytes(StandardCharsets.UTF_8));
        byte[] salida = Arrays.copyOf(vector, bytesVector + cifrado.length);
        System.arraycopy(cifrado, 0, salida, bytesVector, cifrado.length);
        return Base64.getEncoder().encodeToString(salida);
    }

    @Override
    public String descifrar(String textoCifrado, String clave) {
        byte[] entrada = Base64.getDecoder().decode(Objects.requireNonNull(textoCifrado, "textoCifrado"));
        if (entrada.length < bytesVector) {
            throw new IllegalArgumentException("El registro de contingencia está incompleto.");
        }
        byte[] vector = Arrays.copyOf(entrada, bytesVector);
        byte[] plano = aplicar(Cipher.DECRYPT_MODE, clave, vector, Arrays.copyOfRange(entrada, bytesVector, entrada.length));
        return new String(plano, StandardCharsets.UTF_8);
    }

    private byte[] aplicar(int modo, String clave, byte[] vector, byte[] entrada) {
        byte[] material = Base64.getDecoder().decode(Objects.requireNonNull(clave, "clave"));
        if (material.length < bytesClave) {
            throw new IllegalArgumentException("La clave de contingencia es muy corta para " + obtenerCodigo() + ".");
        }
        try {
            Cipher cifrador = Cipher.getInstance(transformacion);
            cifrador.init(modo, new SecretKeySpec(material, 0, bytesClave, algoritmoClave), parametros(vector));
            return cifrador.doFinal(entrada);
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("No se pudo aplicar " + obtenerCodigo() + " al registro de contingencia.", e);
        }
    }
}
