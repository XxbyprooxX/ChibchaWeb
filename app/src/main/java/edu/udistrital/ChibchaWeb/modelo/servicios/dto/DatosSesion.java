package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

import java.util.List;

/**
 * Datos del usuario autenticado que necesita la interfaz: perfil, rol y módulos habilitados en orden.
 *
 * @trace CU-ACC-002
 */
public record DatosSesion(String nombreUsuario, String nombrePersona, String codigoRol, String nombreRol,
                          List<ModuloHabilitado> modulos) {
    public DatosSesion {
        modulos = List.copyOf(modulos);
    }
}
