package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.CatalogoIncompleto;

import java.util.Objects;

/**
 * Parámetro clave-valor de la empresa (umbrales como el máximo de intentos son datos, no constantes en código).
 *
 * @trace dominio:ParametroSistema CU-ACC-002
 */
public class ParametroSistema extends CatalogoBase {
    /** Código del máximo de intentos fallidos de inicio de sesión (ACC-002). */
    public static final String MAX_INTENTOS_SESION = "MAX_INTENTOS_SESION";
    /** Máximo de envíos del código de verificación del correo (ACC-006). */
    public static final String MAX_ENVIOS_CODIGO = "MAX_ENVIOS_CODIGO";
    /** Máximo de intentos fallidos del código de verificación (ACC-006, decisión P2; nuevo en la v16). */
    public static final String MAX_INTENTOS_CODIGO = "MAX_INTENTOS_CODIGO";
    /** Minutos de vigencia de un token de seguridad (ACC-003, ACC-006). */
    public static final String VIGENCIA_TOKEN_MINUTOS = "VIGENCIA_TOKEN_MINUTOS";
    /** Código del Rol que recibe la cuenta de un cliente nuevo (ACC-004, {@code ServicioPerfilCliente.crearPerfil}). */
    public static final String ROL_CLIENTE = "ROL_CLIENTE";
    /** Código del Rol que recibe la cuenta de un distribuidor nuevo (DIST-002, {@code ServicioPerfilDistribuidor.crearPerfil}). */
    public static final String ROL_DISTRIBUIDOR = "ROL_DISTRIBUIDOR";
    /**
     * Algoritmo con el que ACC-004 cifra los datos del cliente en el archivo de contingencia si la base de datos no
     * responde (Strategy, plan v16 punto 4.2): AES_GCM, CHACHA20_POLY1305, BLOWFISH o TRIPLE_DES.
     */
    public static final String ALGORITMO_CONTINGENCIA = "ALGORITMO_CONTINGENCIA";

    private final String valor;

    public ParametroSistema(Long id, String codigo, String nombre, String valor) {
        super(id, codigo, nombre);
        this.valor = Objects.requireNonNull(valor, "valor");
    }

    /** Valor numérico del parámetro; un valor mal configurado es un catálogo incompleto, no un error de programa. */
    public int comoEntero() {
        try {
            return Integer.parseInt(valor.trim());
        } catch (NumberFormatException e) {
            throw new CatalogoIncompleto("El parámetro " + codigo() + " no es numérico: " + valor + ".");
        }
    }

    public String valor() {
        return valor;
    }
}
