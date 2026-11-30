package edu.udistrital.ChibchaWeb.domain.entities;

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

    public int comoEntero() {
        return Integer.parseInt(valor.trim());
    }

    public String valor() {
        return valor;
    }
}
