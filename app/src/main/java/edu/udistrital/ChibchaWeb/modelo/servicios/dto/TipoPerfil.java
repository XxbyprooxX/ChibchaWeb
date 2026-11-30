package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

/**
 * Tipo de perfil que se valida o se crea. Decide qué subclase de Persona construye la Capa de Servicios.
 *
 * @trace CU-ACC-005
 */
public enum TipoPerfil {
    CLIENTE, EMPLEADO, DISTRIBUIDOR
}
