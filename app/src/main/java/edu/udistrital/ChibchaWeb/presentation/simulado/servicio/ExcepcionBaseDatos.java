package edu.udistrital.ChibchaWeb.presentation.simulado.servicio;

/** Error de persistencia; las vistas lo presentan como "mensaje de error de base de datos con opción Aceptar". */
public class ExcepcionBaseDatos extends Exception {
    public ExcepcionBaseDatos(String mensaje) {
        super(mensaje);
    }
}
