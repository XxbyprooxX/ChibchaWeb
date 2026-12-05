package edu.udistrital.ChibchaWeb.modelo.servicios.integracion;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.IPasarelaPago;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.ResultadoTransaccion;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Patrón Adapter (Gamma et al.; Kuchana): <b>Adapter</b> de {@link IPasarelaPago} (Target) para la API simulada de las
 * franquicias {@link SimuladorFranquicia} (Adaptee; {@code AdaptadorFranquiciaSimulada} del modelo v15). Traduce la
 * {@link TarjetaCredito} y los montos en {@link BigDecimal} a la API (número y centavos) y su código de respuesta a
 * {@link ResultadoTransaccion}. Los Client son {@code ServicioValidarDatos} y {@code ServicioCargarPago}.
 *
 * @trace CU-ACC-005 CU-PAG-002
 */
public class AdaptadorFranquiciaSimulada implements IPasarelaPago {
    private static final int DECIMALES_CENTAVOS = 2;
    private final SimuladorFranquicia franquicia;

    public AdaptadorFranquiciaSimulada(SimuladorFranquicia franquicia) {
        this.franquicia = Objects.requireNonNull(franquicia, "franquicia");
    }

    @Override
    public boolean validarTarjeta(TarjetaCredito tarjeta) {
        return SimuladorFranquicia.APROBADA.equals(franquicia.consultarTarjeta(tarjeta.numero()));
    }

    @Override
    public ResultadoTransaccion autorizarCargo(TarjetaCredito tarjeta, BigDecimal monto, String referencia) {
        String respuesta = franquicia.procesar(tarjeta.numero(), centavos(monto, RoundingMode.CEILING),
                centavos(tarjeta.cupoDisponible(), RoundingMode.FLOOR));
        int separador = respuesta.indexOf(SimuladorFranquicia.SEPARADOR);
        String codigo = respuesta.substring(0, separador);
        if (!SimuladorFranquicia.APROBADA.equals(codigo)) {
            return ResultadoTransaccion.rechazado();
        }
        return ResultadoTransaccion.aprobado(respuesta.substring(separador + 1));
    }

    /** La API trabaja en centavos: el monto se redondea hacia arriba y el cupo hacia abajo, para no exceder el cupo. */
    private static long centavos(BigDecimal valor, RoundingMode redondeo) {
        return valor.setScale(DECIMALES_CENTAVOS, redondeo).movePointRight(DECIMALES_CENTAVOS).longValueExact();
    }
}
