package edu.udistrital.ChibchaWeb.modelo.dominio.exceptions;

/**
 * El rol de la sesión no tiene el permiso de la operación, o su alcance PROPIO no le deja ver ese registro
 * (Proxy de protección de las consultas, notas de condición de CONS-001…004: acceso por rol y «únicamente sus propios
 * datos»).
 *
 * @trace dominio:Rol dominio:AlcancePermiso CU-CONS-002 CU-CONS-003 CU-CONS-004
 */
public class AccesoDenegado extends RuntimeException {
    public AccesoDenegado(String mensaje) {
        super(mensaje);
    }
}
