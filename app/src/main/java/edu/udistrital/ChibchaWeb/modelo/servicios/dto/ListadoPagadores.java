package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * Listado de PAG-002 paso 3: cada cliente y distribuidor (por nombre de usuario) con el cupo de sus tarjetas por
 * número, o el error de base de datos. PostgreSQL es la fuente del cupo (G3, G5).
 *
 * @trace CU-PAG-002 DA-PAG-002
 */
public record ListadoPagadores(List<PagadorListado> pagadores, boolean errorConexionBd, String mensaje) {
    /** Un pagador y el cupo disponible de cada una de sus tarjetas. */
    public record PagadorListado(String nombreUsuario, Map<String, BigDecimal> cupoPorTarjeta) {
        public PagadorListado {
            cupoPorTarjeta = Map.copyOf(cupoPorTarjeta);
        }
    }

    public ListadoPagadores {
        pagadores = pagadores == null ? List.of() : List.copyOf(pagadores);
        mensaje = mensaje == null ? "" : mensaje;
    }

    public static ListadoPagadores de(List<PagadorListado> pagadores) {
        return new ListadoPagadores(pagadores, false, "");
    }

    public static ListadoPagadores sinConexion(String mensaje) {
        return new ListadoPagadores(List.of(), true, mensaje);
    }

    public List<String> nombresUsuario() {
        return pagadores.stream().map(PagadorListado::nombreUsuario).toList();
    }
}
