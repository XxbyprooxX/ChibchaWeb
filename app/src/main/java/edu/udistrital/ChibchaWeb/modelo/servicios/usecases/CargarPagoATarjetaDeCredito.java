package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ListadoPagadores;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoCargo;

import java.math.BigDecimal;

/**
 * Interfaz de la Capa de Servicios del caso de uso CU-PAG-002 Cargar Pago a Tarjeta de Crédito, con una operación por
 * paso de sistema. La GUI (controlador) depende solo de ella y {@link ServicioCargarPago} la implementa (plan v16,
 * punto 1).
 *
 * @trace CU-PAG-002 DA-PAG-002
 */
public interface CargarPagoATarjetaDeCredito {
    /** Datos del formulario de cobro. {@code numeroTarjeta} vacío = la tarjeta predeterminada. */
    record Solicitud(String usuarioPagador, String usuarioCobrador, String numeroTarjeta, String motivo,
                     BigDecimal monto) {
    }

    /** «Mostrar listado de clientes y distribuidores». */
    ListadoPagadores listarPagadores();

    /** Busca la tarjeta del pagador, envía el cargo a la franquicia y lo registra si se aprueba. */
    ResultadoCargo cargarPago(Solicitud solicitud);
}
