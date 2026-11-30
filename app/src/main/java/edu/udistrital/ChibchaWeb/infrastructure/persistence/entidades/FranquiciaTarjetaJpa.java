package edu.udistrital.ChibchaWeb.infrastructure.persistence.entidades;

import jakarta.persistence.*;

/**
 * Fila del catálogo franquicia_tarjeta (Modelo de Persistencia v15). Sin lógica: la traduce MapeadorJpa al dominio.
 *
 * @trace dominio:FranquiciaTarjeta
 */
@Entity
@Table(name = "franquicia_tarjeta")
public class FranquiciaTarjetaJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false, unique = true, length = 40)
    public String codigo;

    @Column(nullable = false, length = 120)
    public String nombre;

    @Column(nullable = false)
    public boolean activo = true;

    @Column(name = "longitudes_numero", nullable = false)
    public String longitudesNumero;

    @Column(name = "longitud_codigo_seguridad", nullable = false)
    public int longitudCodigoSeguridad;

    @Column(name = "prefijos", nullable = false)
    public String prefijos;
}
