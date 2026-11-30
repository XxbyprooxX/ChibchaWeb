package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.IPasarelaPago;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.Reloj;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito;

import java.util.Objects;

/**
 * Servicio de la Capa de Servicios (ServicioVerificacionTarjeta del modelo v15, "verificarTarjeta() del ejemplo del
 * profesor"): orquesta las verificaciones atómicas de {@link TarjetaCredito} y, al final, la validación ante la
 * franquicia por {@link IPasarelaPago} (Adapter). Lo usan ACC-005 y, más adelante, PAG-002.
 *
 * @trace CU-ACC-005/FE-3 DS-ACC-005 DA-ACC-005
 */
public class VerificarTarjeta {
    static final String MENSAJE_RECHAZO = "La franquicia rechazó la tarjeta.";

    private final IPasarelaPago pasarela;
    private final Reloj reloj;

    public VerificarTarjeta(IPasarelaPago pasarela, Reloj reloj) {
        this.pasarela = Objects.requireNonNull(pasarela, "pasarela");
        this.reloj = Objects.requireNonNull(reloj, "reloj");
    }

    /**
     * @param codigoSeguridad CVV [0..1]: se verifica si se recibe y nunca se guarda
     */
    public ResultadoValidacion ejecutar(TarjetaCredito tarjeta, String codigoSeguridad) {
        String nombre = tarjeta.franquicia().nombre();
        if (!tarjeta.numeroSoloDigitos()) {
            return rechazo("El número de tarjeta solo debe contener dígitos.");
        }
        if (!tarjeta.verificarNumeroDigitos()) {
            return rechazo("La longitud del número no corresponde a " + nombre + ".");
        }
        if (!tarjeta.verificarFranquicia()) {
            return rechazo("El número no corresponde a una tarjeta " + nombre + ".");
        }
        if (!tarjeta.verificarDigitoControl()) {
            return rechazo("El número de tarjeta no supera la verificación de dígito de control.");
        }
        if (!tarjeta.tieneTitular()) {
            return rechazo("Ingrese el nombre del titular de la tarjeta.");
        }
        if (!tarjeta.tieneMesVencimientoValido()) {
            return rechazo("Mes de vencimiento inválido.");
        }
        if (!tarjeta.verificarVigencia(reloj.hoy())) {
            return rechazo("La tarjeta está vencida.");
        }
        if (codigoSeguridad != null && !tarjeta.verificarCodigoSeguridad(codigoSeguridad)) {
            return rechazo("El código de seguridad debe tener " + tarjeta.franquicia().longitudCodigoSeguridad() + " dígitos.");
        }
        if (!pasarela.validarTarjeta(tarjeta)) {
            return rechazo(MENSAJE_RECHAZO);
        }
        return ResultadoValidacion.datosValidos();
    }

    private static ResultadoValidacion rechazo(String mensaje) {
        return new ResultadoValidacion(CodigoResultadoValidacion.TARJETA_NO_VALIDA, mensaje);
    }
}
