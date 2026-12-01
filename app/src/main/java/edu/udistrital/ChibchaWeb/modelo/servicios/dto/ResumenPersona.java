package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

/**
 * Resultado de una consulta ({@code ResumenPersona} del modelo v15): los datos que muestran la lista y la vista de
 * datos básicos. La pantalla busca su copia por el nombre de usuario.
 *
 * @trace CU-CONS-002 CU-CONS-003 CU-CONS-004
 */
public record ResumenPersona(Long id, String nombreUsuario, String nombreCompleto, String identificacion,
                             String correo, String telefono) {
}
