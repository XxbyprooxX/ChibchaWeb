package edu.udistrital.ChibchaWeb.modelo.servicios.integracion;

import edu.udistrital.ChibchaWeb.modelo.servicios.ports.ErrorRed;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.IRegistradorDominios;

import java.nio.charset.StandardCharsets;
import java.util.Objects;

/**
 * Patrón Adapter (Gamma et al.; Kuchana): <b>Adapter</b> de {@link IRegistradorDominios} (Target) para la API simulada
 * del registrador externo {@link ApiRegistradorExterno} (Adaptee). Traduce el estado de texto a {@code boolean} y el
 * código HTTP a {@link ErrorRed}. El Client es {@code ServicioSolicitarRegistroDominio}.
 *
 * @trace CU-DOM-002 dominio:IRegistradorDominios
 */
public class AdaptadorRegistradorExterno implements IRegistradorDominios {
    static final String MENSAJE_SIN_RESPUESTA = "El registrador externo no responde.";
    private final ApiRegistradorExterno registrador;

    public AdaptadorRegistradorExterno(ApiRegistradorExterno registrador) {
        this.registrador = Objects.requireNonNull(registrador, "registrador");
    }

    @Override
    public boolean verificarDisponibilidad(String url) {
        return ApiRegistradorExterno.DISPONIBLE.equals(registrador.consultar(url));
    }

    @Override
    public void enviarSolicitud(String contenidoXml) {
        int codigo = registrador.recibirArchivo(contenidoXml.getBytes(StandardCharsets.UTF_8));
        if (codigo != ApiRegistradorExterno.HTTP_ACEPTADO) {
            throw new ErrorRed(MENSAJE_SIN_RESPUESTA);
        }
    }
}
