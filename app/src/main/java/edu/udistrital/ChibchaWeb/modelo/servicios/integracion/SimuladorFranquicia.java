package edu.udistrital.ChibchaWeb.modelo.servicios.integracion;

import java.util.Objects;
import java.util.function.DoubleSupplier;

/**
 * Patrón Adapter (Gamma et al.; Kuchana): <b>Adaptee</b>. API simulada de las franquicias de tarjetas (RF-04: «API
 * simulada de tarjetas»). Su interfaz es la de un sistema externo e <b>incompatible</b> con {@code IPasarelaPago}: no
 * conoce el dominio, recibe el número de la tarjeta y montos en centavos y responde con códigos de texto al estilo de
 * las redes de pago. {@link AdaptadorFranquiciaSimulada} la traduce.
 *
 * <p>La franquicia acepta toda tarjeta que ya superó las verificaciones atómicas del dominio. Un cargo se rechaza si
 * supera el cupo o, como en la GUI presentada, al azar el 8 % de las veces (G3); el azar se inyecta.
 *
 * @trace CU-ACC-005 CU-PAG-002
 */
public class SimuladorFranquicia {
    /** Respuesta de la red: aprobada. */
    public static final String APROBADA = "00";
    /** Respuesta de la red: fondos (cupo) insuficientes. */
    public static final String FONDOS_INSUFICIENTES = "51";
    /** Respuesta de la red: rechazada por el emisor. */
    public static final String RECHAZADA = "05";
    static final String SEPARADOR = "|";
    private static final double PROBABILIDAD_RECHAZO = 0.08;
    private static final int RANGO_CODIGO = 1_000_000;
    private final DoubleSupplier azar;

    public SimuladorFranquicia() {
        this(Math::random);
    }

    public SimuladorFranquicia(DoubleSupplier azar) {
        this.azar = Objects.requireNonNull(azar, "azar");
    }

    /** Consulta de la tarjeta: la franquicia simulada la acepta siempre. */
    public String consultarTarjeta(String numero) {
        return APROBADA;
    }

    /**
     * Procesa un cargo.
     *
     * @return {@code "00|AUT-nnnnnn"} si se aprueba, {@code "51|"} si supera el cupo o {@code "05|"} si se rechaza
     */
    public String procesar(String numero, long montoEnCentavos, long cupoEnCentavos) {
        if (montoEnCentavos > cupoEnCentavos) {
            return FONDOS_INSUFICIENTES + SEPARADOR;
        }
        double sorteo = azar.getAsDouble();
        if (sorteo <= PROBABILIDAD_RECHAZO) {
            return RECHAZADA + SEPARADOR;
        }
        return APROBADA + SEPARADOR + "AUT-%06d".formatted((int) (sorteo * RANGO_CODIGO) % RANGO_CODIGO);
    }
}
