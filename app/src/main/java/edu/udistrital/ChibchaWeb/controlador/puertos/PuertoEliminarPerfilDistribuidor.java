package edu.udistrital.ChibchaWeb.controlador.puertos;

import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionRed;

/**
 * Puerto de la interfaz gráfica: Eliminar perfil de distribuidor.
 *
 * @trace CU-DIST-004
 */
public interface PuertoEliminarPerfilDistribuidor extends PuertoListaDistribuidores {
    void eliminarDistribuidor(Distribuidor ds) throws ExcepcionBaseDatos, ExcepcionNegocio;
}
