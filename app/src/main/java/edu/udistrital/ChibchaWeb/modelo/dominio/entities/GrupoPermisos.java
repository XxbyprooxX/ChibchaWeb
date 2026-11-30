package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

/**
 * Composite: <b>Composite</b>. Agrupa permisos simples u otros grupos (agregación compartida). Redefine la gestión de
 * hijos (addComponent/getComponent de Kuchana, p. 154) y delega en cada hijo las operaciones uniformes.
 *
 * @trace dominio:GrupoPermisos CU-ACC-002
 */
public class GrupoPermisos extends Permiso {
    private final List<Permiso> hijos = new ArrayList<>();

    public GrupoPermisos(Long id, String codigo, String nombre, ModuloSistema modulo) {
        super(id, codigo, nombre, modulo);
    }

    @Override
    public boolean otorga(String codigoOperacion) {
        return hijos.stream().anyMatch(h -> h.otorga(codigoOperacion));
    }

    @Override
    public List<String> obtenerOperaciones() {
        LinkedHashSet<String> operaciones = new LinkedHashSet<>();
        hijos.forEach(h -> operaciones.addAll(h.obtenerOperaciones()));
        return List.copyOf(operaciones);
    }

    /** Su módulo y los de sus hijos. */
    @Override
    public List<ModuloSistema> obtenerModulos() {
        java.util.Map<String, ModuloSistema> porCodigo = new java.util.LinkedHashMap<>();
        porCodigo.put(modulo().codigo(), modulo());
        hijos.forEach(h -> h.obtenerModulos().forEach(m -> porCodigo.putIfAbsent(m.codigo(), m)));
        return List.copyOf(porCodigo.values());
    }

    /** Agrega un hijo; no admite ciclos. */
    @Override
    public void agregar(Permiso permiso) {
        if (permiso.contiene(this)) {
            throw new IllegalArgumentException("Un grupo de permisos no puede contenerse a sí mismo.");
        }
        hijos.add(permiso);
    }

    @Override
    public void remover(Permiso permiso) {
        hijos.remove(permiso);
    }

    @Override
    public Permiso obtenerHijo(int posicion) {
        return hijos.get(posicion);
    }

    @Override
    protected boolean contiene(Permiso otro) {
        return this == otro || hijos.stream().anyMatch(h -> h.contiene(otro));
    }
}
