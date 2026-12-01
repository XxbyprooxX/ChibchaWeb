package edu.udistrital.ChibchaWeb.modelo.dominio.repositories;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cargo;

/**
 * Repository de los cargos (modelo v15: {@code IRepositorioCargos}).
 *
 * @trace dominio:IRepositorioCargos CU-PAG-002
 */
public interface IRepositorioCargos {
    /** Guarda el cargo y, si fue aprobado, el cupo que le queda a la tarjeta, en una transacción (G3). */
    void guardar(Cargo cargo);
}
