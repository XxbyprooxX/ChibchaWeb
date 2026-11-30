package edu.udistrital.ChibchaWeb.infrastructure.persistence.entidades;

import jakarta.persistence.*;

/**
 * Fila del catálogo tipo_identificacion (Modelo de Persistencia v15). Sin lógica: la traduce MapeadorJpa al dominio.
 *
 * @trace dominio:TipoIdentificacion
 */
@Entity
@Table(name = "tipo_identificacion")
public class TipoIdentificacionJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false, unique = true, length = 40)
    public String codigo;

    @Column(nullable = false, length = 120)
    public String nombre;

    @Column(nullable = false)
    public boolean activo = true;

    @Column(name = "patron_formato", nullable = false)
    public String patronFormato;

    @Column(name = "longitud_minima", nullable = false)
    public int longitudMinima;

    @Column(name = "longitud_maxima", nullable = false)
    public int longitudMaxima;
}
