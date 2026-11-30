package edu.udistrital.ChibchaWeb.presentation.simulado.servicio;

/** Regla de negocio incumplida (cuenta no encontrada, código inválido, límite alcanzado, etc.). */
public class ExcepcionNegocio extends Exception {
    public ExcepcionNegocio(String mensaje) {
        super(mensaje);
    }
}
