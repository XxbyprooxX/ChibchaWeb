package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

import java.util.Objects;

/**
 * Resultado de guardar el perfil de ACC-004, con el mensaje que muestra la pantalla.
 *
 * @trace CU-ACC-004
 */
public record ResultadoCrearPerfil(CodigoCrearPerfil codigo, String mensaje) {
    public ResultadoCrearPerfil {
        Objects.requireNonNull(codigo, "codigo");
        mensaje = mensaje == null ? "" : mensaje;
    }

    public boolean exitoso() {
        return codigo == CodigoCrearPerfil.PERFIL_CREADO;
    }
}
