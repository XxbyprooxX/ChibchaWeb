package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;

/**
 * Puerto de la interfaz gráfica: Modificar perfil de distribuidor.
 *
 * @trace CU-DIST-003
 */
public interface PuertoModificarPerfilDistribuidor extends PuertoListaDistribuidores {
    void actualizarDistribuidor(Distribuidor ds, DatosPerfil d) throws ExcepcionBaseDatos;
}
