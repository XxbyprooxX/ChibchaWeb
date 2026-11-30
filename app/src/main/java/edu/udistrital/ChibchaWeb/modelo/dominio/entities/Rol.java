package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Rol de aplicación (catálogo). Composite: <b>Client</b>: recorre sus permisos de forma uniforme, sean simples o
 * grupos, para responder qué operaciones y qué módulos tiene habilitados (RF-31).
 *
 * @trace dominio:Rol CU-ACC-002
 */
public class Rol extends CatalogoBase {
    private final List<AsignacionPermiso> asignaciones = new ArrayList<>();

    public Rol(Long id, String codigo, String nombre) {
        super(id, codigo, nombre);
    }

    /** Asigna un permiso con su alcance; no se repite un permiso ya asignado. */
    public void agregarPermiso(Permiso permiso, AlcancePermiso alcance) {
        if (asignaciones.stream().noneMatch(a -> a.permiso() == permiso)) {
            asignaciones.add(new AsignacionPermiso(permiso, alcance));
        }
    }

    public boolean tienePermiso(String codigoOperacion) {
        return asignaciones.stream().anyMatch(a -> a.permiso().otorga(codigoOperacion));
    }

    public Optional<AlcancePermiso> obtenerAlcance(String codigoOperacion) {
        return asignaciones.stream().filter(a -> a.permiso().otorga(codigoOperacion)).map(AsignacionPermiso::alcance)
                .max(Comparator.naturalOrder());
    }

    /** Módulos que el rol puede ver, sin repetir y en el orden del menú principal. */
    public List<ModuloSistema> obtenerModulosHabilitados() {
        java.util.Map<String, ModuloSistema> porCodigo = new java.util.LinkedHashMap<>();
        asignaciones.forEach(a -> a.permiso().obtenerModulos().forEach(m -> porCodigo.putIfAbsent(m.codigo(), m)));
        return porCodigo.values().stream().sorted(Comparator.comparingInt(ModuloSistema::orden)).toList();
    }

    public List<Permiso> obtenerPermisos() {
        return asignaciones.stream().map(AsignacionPermiso::permiso).toList();
    }
}
