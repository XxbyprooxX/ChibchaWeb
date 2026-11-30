package edu.udistrital.ChibchaWeb.application.usecases;

import edu.udistrital.ChibchaWeb.domain.repositories.IRepositorioAreasEmpleado;
import edu.udistrital.ChibchaWeb.domain.repositories.IRepositorioCategoriasDistribuidor;
import edu.udistrital.ChibchaWeb.domain.repositories.IRepositorioFranquicias;
import edu.udistrital.ChibchaWeb.domain.repositories.IRepositorioNivelesSoporte;
import edu.udistrital.ChibchaWeb.domain.repositories.IRepositorioPeriodosPago;
import edu.udistrital.ChibchaWeb.domain.repositories.IRepositorioPlanesHosting;
import edu.udistrital.ChibchaWeb.domain.repositories.IRepositorioTiposIdentificacion;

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
