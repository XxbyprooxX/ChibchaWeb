package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;

/**
 * Puerto de la interfaz gráfica: Ordenar la eliminación del propio perfil.
 *
 * @trace CU-CLI-004
 */
public interface PuertoOrdenarEliminacionPerfilCliente {
    SolicitudEliminacion solicitudPendiente(Cliente c);
    SolicitudEliminacion ordenarEliminacion(Cliente c, String motivo) throws ExcepcionBaseDatos, ExcepcionNegocio;
}
