package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

import java.time.LocalDateTime;

public class Usuario {
    private long id;
    private String nombreUsuario;
    private String hashCredencial;
    private EstadoCuenta estadoCuenta = EstadoCuenta.ACTIVA;
    private int intentosFallidos;
    private LocalDateTime fechaUltimoAcceso;
    private boolean correoVerificado;
    private Rol rol;
    private Persona persona;

    public Usuario(long id, String nombreUsuario, String hashCredencial, Rol rol) {
        this.id = id;
        this.nombreUsuario = nombreUsuario;
        this.hashCredencial = hashCredencial;
        this.rol = rol;
    }

    public long getId() { return id; }
    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String nombreUsuario) { this.nombreUsuario = nombreUsuario; }
    public String getHashCredencial() { return hashCredencial; }
    public void setHashCredencial(String hashCredencial) { this.hashCredencial = hashCredencial; }
    public EstadoCuenta getEstadoCuenta() { return estadoCuenta; }
    public void setEstadoCuenta(EstadoCuenta estadoCuenta) { this.estadoCuenta = estadoCuenta; }
    public int getIntentosFallidos() { return intentosFallidos; }
    public void setIntentosFallidos(int intentosFallidos) { this.intentosFallidos = intentosFallidos; }
    public LocalDateTime getFechaUltimoAcceso() { return fechaUltimoAcceso; }
    public void setFechaUltimoAcceso(LocalDateTime fechaUltimoAcceso) { this.fechaUltimoAcceso = fechaUltimoAcceso; }
    public boolean isCorreoVerificado() { return correoVerificado; }
    public void setCorreoVerificado(boolean correoVerificado) { this.correoVerificado = correoVerificado; }
    public Rol getRol() { return rol; }
    public void setRol(Rol rol) { this.rol = rol; }
    public Persona getPersona() { return persona; }
    public void setPersona(Persona persona) { this.persona = persona; }
}
