package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;
import java.util.List;

/**
 * Puerto de la interfaz gráfica: Datos que muestran el panel de inicio y los menús "Gestionar ...".
 *
 * @trace CU-ACC-001 CU-CLI-001 CU-EMP-001 CU-DIST-001 CU-TCK-001
 */
public interface PuertoResumen {
    List<Cliente> clientes();
    List<Empleado> empleados();
    List<Distribuidor> distribuidores();
    List<SolicitudEliminacion> solicitudesEliminacion();
    List<Cargo> cargos();
    List<ChequeComision> cheques();
    List<Ticket> tickets();
}
