package edu.udistrital.ChibchaWeb.infrastructure.persistence.entidades;

import jakarta.persistence.*;

/**
 * Fila de parametro_sistema (clave-valor de la empresa).
 *
 * @trace dominio:ParametroSistema
 */
@Entity
@Table(name = "parametro_sistema")
public class ParametroSistemaJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false, unique = true, length = 40)
    public String codigo;

    @Column(nullable = false, length = 120)
    public String nombre;

    @Column(nullable = false)
    public boolean activo = true;

    @Column(nullable = false, length = 200)
    public String valor;
}
