package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.util.Objects;

/**
 * Módulo funcional de la interfaz (Clientes, Empleados…). Se usa para cargar la ventana principal según el rol (RF-31).
 *
 * @trace dominio:ModuloSistema CU-ACC-002
 */
public class ModuloSistema extends CatalogoBase {
    private final int orden;
    private final String rutaVista;
    private final String casoDeUsoGestion;

    public ModuloSistema(Long id, String codigo, String nombre, int orden, String rutaVista, String casoDeUsoGestion) {
        super(id, codigo, nombre);
        this.orden = orden;
        this.rutaVista = Objects.requireNonNull(rutaVista, "rutaVista");
        this.casoDeUsoGestion = casoDeUsoGestion;
    }

    public boolean precedeA(ModuloSistema otro) {
        return orden < otro.orden;
    }

    public int orden() {
        return orden;
    }

    public String rutaVista() {
        return rutaVista;
    }

    public String casoDeUsoGestion() {
        return casoDeUsoGestion;
    }
}
