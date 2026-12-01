package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

/**
 * Resultados de ACC-001: el camino de DA-ACC-001 y las ramas de error de la decisión S2 = a.
 *
 * @trace CU-ACC-001 DA-ACC-001
 */
public enum CodigoCargaInterfaz {
    /** «Cargar Datos Iniciales De Empresa» → «Mostrar opciones de acceso». */
    INTERFAZ_CARGADA,
    /** Falta un parámetro de la empresa o no es válido (S2 = a; rama nueva para el DA v16). */
    DATOS_INICIALES_INCOMPLETOS,
    /** «Error al conectar a la base de datos» (S2 = a; rama nueva para el DA v16). */
    ERROR_CONEXION_BD
}
