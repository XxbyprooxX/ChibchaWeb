package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;
import java.math.BigDecimal;
import java.util.List;

/**
 * Puerto de la interfaz gráfica: Cargar pago a tarjeta de crédito.
 *
 * @trace CU-PAG-002
 */
public interface PuertoCargarPago {
    List<Pagador> pagadores() throws ExcepcionBaseDatos;
    BigDecimal valorSugerido(Pagador p);
    Cargo cargarPago(Pagador pagador, TarjetaCredito tarjeta, BigDecimal monto, String motivo, String cobrador) throws ExcepcionBaseDatos, ExcepcionNegocio;
}
