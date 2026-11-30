package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

/**
 * Nivel de servicio de soporte técnico (1, 2, 3…).
 *
 * @trace dominio:NivelSoporte
 */
public class NivelSoporte extends CatalogoBase {
    private final int numero;

    public NivelSoporte(Long id, String codigo, String nombre, int numero) {
        super(id, codigo, nombre);
        this.numero = numero;
    }

    public boolean esSuperiorA(NivelSoporte otro) {
        return numero > otro.numero;
    }

    public int numero() {
        return numero;
    }
}
