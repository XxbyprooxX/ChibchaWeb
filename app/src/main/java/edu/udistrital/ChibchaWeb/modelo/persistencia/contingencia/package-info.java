/**
 * Persistencia de contingencia (patrón Strategy, plan v16 punto 4.2): si la base de datos no está disponible al crear
 * un perfil (ACC-004), los datos del cliente se guardan en un archivo plano cifrado con uno de cuatro algoritmos del
 * JDK (AES_GCM, CHACHA20_POLY1305, BLOWFISH o TRIPLE_DES), elegido en tiempo de ejecución con el parámetro del sistema {@code ALGORITMO_CONTINGENCIA}.
 */
package edu.udistrital.ChibchaWeb.modelo.persistencia.contingencia;
