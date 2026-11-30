package edu.udistrital.ChibchaWeb.infrastructure.persistence.entidades;

import jakarta.persistence.*;

/**
 * Valor embebido de la dirección en la tabla persona (Embedded Value, Fowler p. 268).
 *
 * @trace dominio:Direccion
 */
@Embeddable
public class DireccionJpa {
    @Column(name = "direccion_linea")
    public String linea;

    @Column(name = "direccion_ciudad")
    public String ciudad;

    @Column(name = "direccion_departamento")
    public String departamento;

    @Column(name = "direccion_pais")
    public String pais;

    @Column(name = "direccion_codigo_postal")
    public String codigoPostal;
}
