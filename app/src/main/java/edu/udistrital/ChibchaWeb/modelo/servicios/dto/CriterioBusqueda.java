package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

import java.util.Locale;
import java.util.Objects;

/**
 * Criterio de búsqueda de las consultas ({@code CriterioBusqueda} del modelo v15). Tiene los campos del formulario de
 * filtros de la GUI. El Proxy de protección le pone el {@code idPropietario} cuando el alcance es PROPIO.
 *
 * @trace CU-CONS-002 CU-CONS-003 CU-CONS-004
 */
public record CriterioBusqueda(Campo campo, String valor, Long idPropietario) {
    /** Campos del formulario de filtros («Ingresar criterios de búsqueda»). */
    public enum Campo { TODOS, IDENTIFICACION, USUARIO, CORREO, TELEFONO, NOMBRE }

    public CriterioBusqueda {
        Objects.requireNonNull(campo, "campo");
        valor = valor == null ? "" : valor.trim().toLowerCase(Locale.ROOT);
    }

    public CriterioBusqueda(Campo campo, String valor) {
        this(campo, valor, null);
    }

    /** Sin filtro: todos los registros que el alcance permita. */
    public static CriterioBusqueda todos() {
        return new CriterioBusqueda(Campo.TODOS, "");
    }

    /** {@code criterio.setIdPropietario(...)} del modelo: limita la búsqueda a la persona en sesión. */
    public CriterioBusqueda conPropietario(Long id) {
        return new CriterioBusqueda(campo, valor, Objects.requireNonNull(id, "id"));
    }
}
