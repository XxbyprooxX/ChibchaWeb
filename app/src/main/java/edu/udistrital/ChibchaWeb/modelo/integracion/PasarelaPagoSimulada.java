package edu.udistrital.ChibchaWeb.modelo.integracion;

import edu.udistrital.ChibchaWeb.modelo.servicios.ports.IPasarelaPago;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito;

/**
 * Patrón Adapter (Gamma et al.; Kuchana): <b>Adapter</b> de {@link IPasarelaPago} para la API simulada de las
 * franquicias (RF-04: "API simulada de tarjetas"). La franquicia simulada acepta toda tarjeta que ya superó las
 * verificaciones atómicas; las reglas de formato las aplica el dominio. La autorización de cargos llega con PAG-002.
 *
 * @trace CU-ACC-005 CU-PAG-002
 */
public class PasarelaPagoSimulada implements IPasarelaPago {
    @Override
    public boolean validarTarjeta(TarjetaCredito tarjeta) {
        return true;
    }
}
