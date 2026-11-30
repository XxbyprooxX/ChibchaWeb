package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

/**
 * Resultado de un paso de ACC-006, con los contadores que muestra el formulario de verificación.
 *
 * @trace CU-ACC-006
 */
public record ResultadoVerificacionCorreo(CodigoVerificacionCorreo codigo, String mensaje, int enviosRealizados,
                                          int intentosRestantes) {
    public boolean exitoso() {
        return codigo == CodigoVerificacionCorreo.CODIGO_ENVIADO || codigo == CodigoVerificacionCorreo.CORREO_VERIFICADO;
    }
}
