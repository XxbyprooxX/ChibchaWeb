package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;
import java.util.List;

/**
 * Puerto de la interfaz gráfica: Catálogos que muestran los formularios y los filtros.
 *
 * @trace dominio:TipoIdentificacion dominio:PlanHosting dominio:PeriodoPago dominio:FranquiciaTarjeta dominio:AreaEmpleado dominio:CategoriaDistribuidor dominio:NivelSoporte
 */
public interface PuertoCatalogos {
    List<TipoIdentificacion> tiposIdentificacion();
    List<PlanHosting> planes();
    List<PeriodoPago> periodos();
    List<FranquiciaTarjeta> franquicias();
    List<AreaEmpleado> areas();
    List<CategoriaDistribuidor> categorias();
    List<NivelSoporte> niveles();
}
