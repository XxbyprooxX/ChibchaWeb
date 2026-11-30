package edu.udistrital.ChibchaWeb.presentation.simulado.servicio;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;

/** ACC-006 Realizar autenticación en dos pasos (código de verificación enviado al correo). */
public class ServicioVerificacionCorreo implements PuertoVerificacionCorreo {
    public static final int MAX_ENVIOS = 5;
    public static final int MAX_INTENTOS = 3;

    private final String correo;
    private String codigoVigente;
    private int enviosRealizados;
    private int intentosFallidos;
    private boolean verificado;

    public ServicioVerificacionCorreo(String correo) {
        this.correo = correo;
    }

    public NotificadorCorreo.CorreoEnviado enviarCodigo() throws ExcepcionNegocio, ExcepcionRed {
        if (enviosRealizados >= MAX_ENVIOS) {
            throw new ExcepcionNegocio("Se alcanzó el límite de " + MAX_ENVIOS + " envíos del código.");
        }
        codigoVigente = Seguridad.codigoNumerico(6);
        enviosRealizados++;
        return NotificadorCorreo.enviar(correo, "Código de verificación ChibchaWeb",
                "Su código de verificación es " + codigoVigente + ". Vence en 10 minutos.");
    }

    public boolean validar(String codigo) throws ExcepcionNegocio {
        if (intentosFallidos >= MAX_INTENTOS) {
            throw new ExcepcionNegocio("Se agotaron los intentos de verificación.");
        }
        if (codigoVigente != null && codigoVigente.equals(codigo == null ? "" : codigo.trim())) {
            verificado = true;
            return true;
        }
        intentosFallidos++;
        return false;
    }

    public String getCorreo() { return correo; }
    public int getEnviosRealizados() { return enviosRealizados; }
    public int getIntentosRestantes() { return MAX_INTENTOS - intentosFallidos; }
    public boolean isVerificado() { return verificado; }
}
