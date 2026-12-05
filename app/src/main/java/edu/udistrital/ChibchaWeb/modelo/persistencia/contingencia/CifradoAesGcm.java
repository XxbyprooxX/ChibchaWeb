package edu.udistrital.ChibchaWeb.modelo.persistencia.contingencia;

import javax.crypto.spec.GCMParameterSpec;
import java.security.spec.AlgorithmParameterSpec;

/**
 * Patrón Strategy (Gamma et al.; Kuchana): <b>ConcreteStrategy</b>. Código {@value #CODIGO}. AES de 256 bits en modo
 * GCM ({@code AES/GCM/NoPadding}): cifra y autentica el registro. Es la estrategia por defecto.
 *
 * @trace CU-ACC-004/FE-4
 */
public class CifradoAesGcm extends CifradoSimetrico {
    public static final String CODIGO = "AES_GCM";
    private static final int BITS_ETIQUETA = 128;

    public CifradoAesGcm() {
        super("AES/GCM/NoPadding", "AES", 32, 12);
    }

    @Override
    AlgorithmParameterSpec parametros(byte[] vector) {
        return new GCMParameterSpec(BITS_ETIQUETA, vector);
    }

    @Override
    public String obtenerCodigo() {
        return CODIGO;
    }
}
