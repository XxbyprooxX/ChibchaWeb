package edu.udistrital.ChibchaWeb.controlador.puertos;

import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;

/**
 * Puerto de la interfaz gráfica: Cargar interfaz (datos iniciales de la empresa antes de las opciones de acceso).
 *
 * @trace CU-ACC-001 DA-ACC-001
 */
public interface PuertoCargarInterfaz {
    /**
     * @throws ExcepcionBaseDatos si no hay conexión con la base de datos (FE-2)
     * @throws ExcepcionNegocio   si faltan datos iniciales de la empresa (FE-1)
     */
    void cargarInterfaz() throws ExcepcionBaseDatos, ExcepcionNegocio;
}
