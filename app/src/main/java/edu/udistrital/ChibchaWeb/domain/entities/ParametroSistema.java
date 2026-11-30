package edu.udistrital.ChibchaWeb.domain.entities;

import edu.udistrital.ChibchaWeb.domain.exceptions.CatalogoIncompleto;

import java.util.Objects;

/**
 * Parámetro clave-valor de la empresa (umbrales como el máximo de intentos son datos, no constantes en código).
 *
 * @trace dominio:ParametroSistema CU-ACC-002
 */
public class ParametroSistema extends CatalogoBase {
    /** Código del máximo de intentos fallidos de inicio de sesión (ACC-002). */
    public static final String MAX_INTENTOS_SESION = "MAX_INTENTOS_SESION";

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
