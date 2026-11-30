package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioAreasEmpleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioCategoriasDistribuidor;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioFranquicias;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioNivelesSoporte;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPeriodosPago;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPlanesHosting;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioTiposIdentificacion;

import java.util.Objects;

/**
 * Repository de los catálogos que necesita la Capa de Servicios para convertir los códigos del formulario en objetos
 * del dominio (parameter object para no inflar los constructores).
 *
 * @trace CU-ACC-005
 */
public record CatalogosPerfil(IRepositorioTiposIdentificacion tiposIdentificacion, IRepositorioFranquicias franquicias,
                              IRepositorioAreasEmpleado areas, IRepositorioNivelesSoporte niveles,
                              IRepositorioCategoriasDistribuidor categorias, IRepositorioPlanesHosting planes,
                              IRepositorioPeriodosPago periodos) {
    public CatalogosPerfil {
        Objects.requireNonNull(tiposIdentificacion);
        Objects.requireNonNull(franquicias);
        Objects.requireNonNull(areas);
        Objects.requireNonNull(niveles);
        Objects.requireNonNull(categorias);
        Objects.requireNonNull(planes);
        Objects.requireNonNull(periodos);
    }
}
