package edu.udistrital.ChibchaWeb.infrastructure.persistence.entidades;

import jakarta.persistence.*;

/**
 * Fila de modulo_sistema (catálogo de módulos de la interfaz).
 *
 * @trace dominio:ModuloSistema
 */
@Entity
@Table(name = "modulo_sistema")
public class ModuloSistemaJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false, unique = true, length = 40)
    public String codigo;

    @Column(nullable = false, length = 120)
    public String nombre;

    @Column(nullable = false)
    public boolean activo = true;

    @Column(nullable = false)
    public int orden;

    @Column(name = "ruta_vista", nullable = false, length = 60)
    public String rutaVista;

    @Column(name = "caso_de_uso_gestion", length = 20)
    public String casoDeUsoGestion;
}
