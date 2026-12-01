package edu.udistrital.ChibchaWeb.modelo.persistencia.entidades;

import jakarta.persistence.*;

/**
 * Fila de cliente (JOINED con persona).
 *
 * @trace dominio:Cliente
 */
@Entity
@Table(name = "cliente")
@DiscriminatorValue("CLIENTE")
@PrimaryKeyJoinColumn(name = "id", foreignKey = @ForeignKey(name = "FK_cliente_persona"))
public class ClienteJpa extends PersonaJpa {
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @OrderBy("id")
    public java.util.List<SitioWebJpa> sitiosWeb = new java.util.ArrayList<>();

    /** Dominios registrados (DOM-002). */
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @OrderBy("id")
    public java.util.Set<DominioJpa> dominios = new java.util.LinkedHashSet<>();
}
