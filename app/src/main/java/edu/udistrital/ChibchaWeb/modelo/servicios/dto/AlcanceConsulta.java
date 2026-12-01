package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

/**
 * Qué puede consultar el rol de la sesión en un tipo de consulta: nada, solo sus propios datos (alcance PROPIO) o
 * todos los registros (alcance TODOS).
 *
 * @trace CU-CONS-001 dominio:AlcancePermiso
 */
public enum AlcanceConsulta {
    NINGUNO,
    PROPIO,
    TODOS
}
