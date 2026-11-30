package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

import java.util.Objects;
import java.util.Optional;

/**
 * Entrada de ACC-005: los datos del formulario, el tipo de perfil y, si se modifica un perfil existente, su id
 * (para no contar como duplicados sus propios datos).
 *
 * @trace CU-ACC-005
 */
public record SolicitudValidacion(TipoPerfil tipo, DatosPerfil datos, Long idPersonaExistente) {

    public SolicitudValidacion {
        Objects.requireNonNull(tipo, "tipo");
        Objects.requireNonNull(datos, "datos");
    }

    public static SolicitudValidacion alCrear(TipoPerfil tipo, DatosPerfil datos) {
        return new SolicitudValidacion(tipo, datos, null);
    }

    public static SolicitudValidacion alModificar(TipoPerfil tipo, DatosPerfil datos, Long idPersonaExistente) {
        return new SolicitudValidacion(tipo, datos, Objects.requireNonNull(idPersonaExistente, "idPersonaExistente"));
    }

    public Optional<Long> idExistente() {
        return Optional.ofNullable(idPersonaExistente);
    }
}
