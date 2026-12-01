package edu.udistrital.ChibchaWeb.modelo.servicios.ports;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito;

/**
 * Patrón Adapter (Gamma et al.; Kuchana): <b>Target</b>. Interfaz que espera la Capa de Servicios para validar tarjetas
 * ante la franquicia, independiente del proveedor real o simulado. También es un Gateway (Fowler, p. 466).
 *
 * @trace CU-ACC-005 CU-PAG-002
 */
public interface IPasarelaPago {
    /** Valida la tarjeta ante la franquicia. */
    boolean validarTarjeta(TarjetaCredito tarjeta);

    /** Envía el cargo a la franquicia de la tarjeta (PAG-002, simulado). */
    ResultadoTransaccion autorizarCargo(TarjetaCredito tarjeta, java.math.BigDecimal monto, String referencia);
}
