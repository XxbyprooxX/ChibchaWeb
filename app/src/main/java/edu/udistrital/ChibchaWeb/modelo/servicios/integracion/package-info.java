/**
 * Integration Gateway en el borde de la Capa de Servicios (Fowler, ADR-008): Gateway y Adapter hacia sistemas externos
 * (correo, pasarela de pago, registrador, reloj, generadores) que implementan puertos de modelo.servicios.ports.
 * El resto de la Capa de Servicios no los importa: solo el composition root los crea e inyecta.
 */
package edu.udistrital.ChibchaWeb.modelo.servicios.integracion;
