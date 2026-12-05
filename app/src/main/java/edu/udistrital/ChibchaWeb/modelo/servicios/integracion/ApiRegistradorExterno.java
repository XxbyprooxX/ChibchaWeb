package edu.udistrital.ChibchaWeb.modelo.servicios.integracion;

import java.util.Objects;
import java.util.function.DoubleSupplier;

/**
 * Patrón Adapter (Gamma et al.; Kuchana): <b>Adaptee</b>. API simulada del registrador de dominios externo (RF-20). Su
 * interfaz es la de un servicio HTTP e <b>incompatible</b> con {@code IRegistradorDominios}: la disponibilidad llega
 * como un estado de texto y el archivo XML se recibe como bytes y se responde con un código HTTP.
 * {@link AdaptadorRegistradorExterno} la traduce.
 *
 * <p>Como en la GUI presentada, cada opción está disponible con probabilidad 0,7 (el azar se inyecta, S1) y la caída
 * del registrador se simula con {@code -Dchibchaweb.simularErrorRed=true}.
 *
 * @trace CU-DOM-002
 */
public class ApiRegistradorExterno {
    /** Estado de un dominio libre. */
    public static final String DISPONIBLE = "AVAILABLE";
    /** Estado de un dominio ya tomado. */
    public static final String NO_DISPONIBLE = "TAKEN";
    /** Archivo recibido. */
    public static final int HTTP_ACEPTADO = 202;
    /** El registrador no responde. */
    public static final int HTTP_NO_DISPONIBLE = 503;
    private static final double PROBABILIDAD_NO_DISPONIBLE = 0.3;
    private final DoubleSupplier azar;

    public ApiRegistradorExterno(DoubleSupplier azar) {
        this.azar = Objects.requireNonNull(azar, "azar");
    }

    /** Estado del dominio en el registrador: {@link #DISPONIBLE} o {@link #NO_DISPONIBLE}. */
    public String consultar(String dominio) {
        return azar.getAsDouble() > PROBABILIDAD_NO_DISPONIBLE ? DISPONIBLE : NO_DISPONIBLE;
    }

    /** Recibe el archivo XML de la solicitud (bytes UTF-8) y responde con un código HTTP. */
    public int recibirArchivo(byte[] xml) {
        Objects.requireNonNull(xml, "xml");
        return Boolean.getBoolean("chibchaweb.simularErrorRed") ? HTTP_NO_DISPONIBLE : HTTP_ACEPTADO;
    }
}
