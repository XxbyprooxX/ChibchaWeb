package edu.udistrital.ChibchaWeb.presentation.simulado.servicio;

/** Error de comunicación con servicios externos (correo, registrador, franquicia). */
public class ExcepcionRed extends Exception {
    public ExcepcionRed(String mensaje) {
        super(mensaje);
    }
}
