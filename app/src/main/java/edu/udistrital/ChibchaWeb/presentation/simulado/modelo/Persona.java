package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

import java.time.LocalDateTime;

/** Raíz de la jerarquía de perfiles (Persona -> Pagador -> Cliente/Distribuidor, Persona -> Empleado). */
public abstract class Persona {
    private long id;
    private TipoIdentificacion tipoIdentificacion;
    private String identificacion;
    private String nombreCompleto;
    private String correo;
    private String telefono;
    private Direccion direccion = new Direccion();
    private Usuario usuario;
    private final LocalDateTime fechaCreacion = LocalDateTime.now();

    protected Persona(long id) {
        this.id = id;
    }

    public abstract String getTipoPersona();

    public long getId() { return id; }
    public TipoIdentificacion getTipoIdentificacion() { return tipoIdentificacion; }
    public void setTipoIdentificacion(TipoIdentificacion tipoIdentificacion) { this.tipoIdentificacion = tipoIdentificacion; }
    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String identificacion) { this.identificacion = identificacion; }
    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public Direccion getDireccion() { return direccion; }
    public void setDireccion(Direccion direccion) { this.direccion = direccion; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }

    public String getNombreUsuario() {
        return usuario == null ? "" : usuario.getNombreUsuario();
    }

    @Override
    public String toString() {
        return nombreCompleto + " (" + identificacion + ")";
    }
}
