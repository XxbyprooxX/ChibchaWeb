package edu.udistrital.ChibchaWeb.controlador.puertos;

import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionRed;
import java.util.List;

/**
 * Puerto de la interfaz gráfica: Atender las solicitudes de eliminación de perfil.
 *
 * @trace CU-CLI-003
 */
public interface PuertoEliminarPerfilCliente {
    List<SolicitudEliminacion> solicitudesEliminacion() throws ExcepcionBaseDatos;
    void atenderEliminacion(SolicitudEliminacion s) throws ExcepcionBaseDatos;
}
