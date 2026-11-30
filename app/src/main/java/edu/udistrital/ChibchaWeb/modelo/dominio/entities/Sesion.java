package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Contexto del usuario autenticado durante su uso de la aplicación. No se persiste.
 *
 * @trace dominio:Sesion CU-ACC-002
 */
public class Sesion {
    private final Usuario usuario;
    private final LocalDateTime fechaInicio;

    public Sesion(Usuario usuario, LocalDateTime fechaInicio) {
        this.usuario = Objects.requireNonNull(usuario, "usuario");
        this.fechaInicio = Objects.requireNonNull(fechaInicio, "fechaInicio");
    }

    public Usuario usuario() {
        return usuario;
    }

    public LocalDateTime fechaInicio() {
        return fechaInicio;
    }
}
