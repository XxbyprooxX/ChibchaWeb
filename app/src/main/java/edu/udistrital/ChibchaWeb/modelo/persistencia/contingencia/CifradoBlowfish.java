package edu.udistrital.ChibchaWeb.modelo.persistencia.contingencia;

import javax.crypto.spec.IvParameterSpec;
import java.security.spec.AlgorithmParameterSpec;

/**
 * Patrón Strategy (Gamma et al.; Kuchana): <b>ConcreteStrategy</b>. Código {@value #CODIGO}. Blowfish con clave de 128
 * bits en modo CBC ({@code Blowfish/CBC/PKCS5Padding}).
 *
 * @trace CU-ACC-004/FE-4
 */
public class CifradoBlowfish extends CifradoSimetrico {
    public static final String CODIGO = "BLOWFISH";

    public CifradoBlowfish() {
        super("Blowfish/CBC/PKCS5Padding", "Blowfish", 16, 8);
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
