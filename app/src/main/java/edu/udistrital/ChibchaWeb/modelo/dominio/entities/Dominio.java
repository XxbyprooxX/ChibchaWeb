package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Optional;

/**
 * Dominio registrado o transferido a nombre de un cliente (parte de {@link Cliente}). DOM-002: «Guardar dominio
 * registrado en el almacén Cliente».
 *
 * @trace dominio:Dominio CU-DOM-002
 */
public class Dominio extends EntidadBase {
    private final String url;
    private final LocalDate fechaRegistro;
    private final LocalDate fechaVencimiento;
    private final TipoSolicitudDominio origen;

    public Dominio(Long id, String url, LocalDate fechaRegistro, LocalDate fechaVencimiento, TipoSolicitudDominio origen) {
        super(id);
        this.url = Objects.requireNonNull(url, "url");
        this.fechaRegistro = Objects.requireNonNull(fechaRegistro, "fechaRegistro");
        this.fechaVencimiento = fechaVencimiento;
        this.origen = Objects.requireNonNull(origen, "origen");
    }

    /** Vigente si no tiene vencimiento o si la fecha es anterior a él. */
    public boolean estaVigente(LocalDate fecha) {
        return fechaVencimiento == null || fecha.isBefore(fechaVencimiento);
    }

    public String url() {
        return url;
    }

    public LocalDate fechaRegistro() {
        return fechaRegistro;
    }

    public Optional<LocalDate> fechaVencimiento() {
        return Optional.ofNullable(fechaVencimiento);
    }

    public TipoSolicitudDominio origen() {
        return origen;
    }
}
