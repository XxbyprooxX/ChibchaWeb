package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;

/**
 * Puerto de la interfaz gráfica: Eliminar perfil de distribuidor.
 *
 * @trace CU-DIST-004
 */
public interface PuertoEliminarPerfilDistribuidor extends PuertoListaDistribuidores {
    void eliminarDistribuidor(Distribuidor ds) throws ExcepcionBaseDatos;
}
