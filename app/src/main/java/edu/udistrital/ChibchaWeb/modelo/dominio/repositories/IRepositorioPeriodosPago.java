package edu.udistrital.ChibchaWeb.modelo.dominio.repositories;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.PeriodoPago;
import java.util.Optional;

/**
 * Catálogo de periodos de pago.
 * Repository (Fowler, PoEAA p. 322): interfaz del modelo de dominio; la implementa la capa de persistencia.
 *
 * @trace dominio:IRepositorioPeriodosPago CU-ACC-005
 */
public interface IRepositorioPeriodosPago {
    Optional<PeriodoPago> buscarPorCodigo(String codigo);
}
