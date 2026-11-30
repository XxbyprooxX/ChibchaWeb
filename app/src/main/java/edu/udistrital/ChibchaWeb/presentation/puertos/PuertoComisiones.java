package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioComisiones.DetalleComision;
import java.util.List;

/**
 * Puerto de la interfaz gráfica: Cheques por comisiones. Fuera de alcance (contrato, cláusula segunda).
 *
 * @trace CU-DIST-005 CU-DIST-006 CU-DIST-007 (fuera de alcance)
 */
public interface PuertoComisiones {
    List<Venta> ventasActivas(Distribuidor d);
    DetalleComision calcular(Distribuidor d) throws ExcepcionBaseDatos;
    ChequeComision generarCheque(DetalleComision det) throws ExcepcionBaseDatos, ExcepcionNegocio;
    List<ChequeComision> cheques(Distribuidor d);
}
