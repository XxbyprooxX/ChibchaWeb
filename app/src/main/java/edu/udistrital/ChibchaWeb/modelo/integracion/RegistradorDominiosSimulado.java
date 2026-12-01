package edu.udistrital.ChibchaWeb.modelo.integracion;

import edu.udistrital.ChibchaWeb.modelo.servicios.ports.ErrorRed;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.IRegistradorDominios;

import java.util.Objects;
import java.util.function.DoubleSupplier;

/**
 * Adapter del registrador de dominios externo: la GUI presentada simula su respuesta (cada opción está disponible con
 * probabilidad 0,7) y su caída con {@code -Dchibchaweb.simularErrorRed=true}. El azar se inyecta (S1).
 *
 * @trace CU-DOM-002 dominio:IRegistradorDominios
 */
public class RegistradorDominiosSimulado implements IRegistradorDominios {
    static final String MENSAJE_SIN_RESPUESTA = "El registrador externo no responde.";
    private static final double PROBABILIDAD_NO_DISPONIBLE = 0.3;
    private final DoubleSupplier azar;

    public RegistradorDominiosSimulado(DoubleSupplier azar) {
        this.azar = Objects.requireNonNull(azar, "azar");
    }

    @Override
    public boolean verificarDisponibilidad(String url) {
        return azar.getAsDouble() > PROBABILIDAD_NO_DISPONIBLE;
    }

    @Override
    public void enviarSolicitud(String contenidoXml) {
        if (Boolean.getBoolean("chibchaweb.simularErrorRed")) {
            throw new ErrorRed(MENSAJE_SIN_RESPUESTA);
        }
    }
}
