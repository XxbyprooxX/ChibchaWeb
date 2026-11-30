package edu.udistrital.ChibchaWeb.dobles;

import edu.udistrital.ChibchaWeb.application.ports.Reloj;

import java.time.LocalDate;

/** Reloj de prueba con una fecha fija. */
public record RelojFijo(LocalDate hoy) implements Reloj {
}
