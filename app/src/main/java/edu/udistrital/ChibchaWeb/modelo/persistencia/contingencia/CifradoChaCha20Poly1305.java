package edu.udistrital.ChibchaWeb.modelo.persistencia.contingencia;

import javax.crypto.spec.IvParameterSpec;
import java.security.spec.AlgorithmParameterSpec;

/**
 * Patrón Strategy (Gamma et al.; Kuchana): <b>ConcreteStrategy</b>. Código {@value #CODIGO}. ChaCha20 con autenticación
 * Poly1305 ({@code ChaCha20-Poly1305}, clave de 256 bits).
 *
 * @trace CU-ACC-004/FE-4
 */
public class CifradoChaCha20Poly1305 extends CifradoSimetrico {
    public static final String CODIGO = "CHACHA20_POLY1305";

    public CifradoChaCha20Poly1305() {
        super("ChaCha20-Poly1305", "ChaCha20", 32, 12);
    }

    @Override
    AlgorithmParameterSpec parametros(byte[] vector) {
        return new IvParameterSpec(vector);
    }

    @Override
    public String obtenerCodigo() {
        return CODIGO;
    }
}
