package edu.udistrital.ChibchaWeb.modelo.persistencia.contingencia;

/**
 * Patrón Strategy (Gamma et al.; Kuchana): <b>Strategy</b>. Estrategia de cifrado de la persistencia de contingencia
 * (modelo v16, paquete «Persistencia de Contingencia»). Cada implementación encapsula un algoritmo de la JCA;
 * {@link AlmacenContingenciaArchivo} (Context) la elige en tiempo de ejecución por su código. Un algoritmo nuevo se
 * agrega sin tocar los servicios (RNF-04).
 *
 * @trace CU-ACC-004/FE-4 DA-ACC-004
 */
public interface IAlgoritmoCifrado {
    /** Código con el que se selecciona el algoritmo (parámetro {@code ALGORITMO_CONTINGENCIA}). */
    String obtenerCodigo();

    /** Cifra el texto y retorna el resultado en Base64 (incluye el vector de inicialización). */
    String cifrar(String textoPlano, String clave);

    /** Descifra un texto producido por {@link #cifrar} con la misma clave. */
    String descifrar(String textoCifrado, String clave);
}
