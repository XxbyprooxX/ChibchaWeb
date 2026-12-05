package edu.udistrital.ChibchaWeb.modelo.persistencia.contingencia;

import javax.crypto.spec.IvParameterSpec;
import java.security.spec.AlgorithmParameterSpec;

/**
 * Patrón Strategy (Gamma et al.; Kuchana): <b>ConcreteStrategy</b>. Código {@value #CODIGO}. Triple DES con clave de
 * 192 bits en modo CBC ({@code DESede/CBC/PKCS5Padding}).
 *
 * @trace CU-ACC-004/FE-4
 */
public class CifradoTripleDes extends CifradoSimetrico {
    public static final String CODIGO = "TRIPLE_DES";

    public CifradoTripleDes() {
        super("DESede/CBC/PKCS5Padding", "DESede", 24, 8);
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
