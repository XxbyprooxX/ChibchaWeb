package edu.udistrital.ChibchaWeb.modelo.integracion;

import edu.udistrital.ChibchaWeb.modelo.servicios.ports.IPasarelaPago;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.ResultadoTransaccion;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.function.DoubleSupplier;

/**
 * Patrón Adapter (Gamma et al.; Kuchana): <b>Adapter</b> de {@link IPasarelaPago} para la API simulada de las
 * franquicias (RF-04: "API simulada de tarjetas"; {@code AdaptadorFranquiciaSimulada} del modelo v15). La franquicia
 * acepta toda tarjeta que ya superó las verificaciones atómicas del dominio. Un cargo se rechaza si supera el cupo o,
 * como en la GUI presentada, al azar el 8 % de las veces (G3); el azar se inyecta.
 *
 * @trace CU-ACC-005 CU-PAG-002
 */
public class PasarelaPagoSimulada implements IPasarelaPago {
    private static final double PROBABILIDAD_RECHAZO = 0.08;
    private static final int RANGO_CODIGO = 1_000_000;
    private final DoubleSupplier azar;

    public PasarelaPagoSimulada() {
        this(Math::random);
    }

    public PasarelaPagoSimulada(DoubleSupplier azar) {
        this.azar = Objects.requireNonNull(azar, "azar");
    }

    @Override
    public boolean validarTarjeta(TarjetaCredito tarjeta) {
        return true;
    }

    @Override
    public ResultadoTransaccion autorizarCargo(TarjetaCredito tarjeta, BigDecimal monto, String referencia) {
        double sorteo = azar.getAsDouble();
        if (!tarjeta.verificarSaldo(monto) || sorteo <= PROBABILIDAD_RECHAZO) {
            return ResultadoTransaccion.rechazado();
        }
        return ResultadoTransaccion.aprobado("AUT-%06d".formatted((int) (sorteo * RANGO_CODIGO) % RANGO_CODIGO));
    }
}
