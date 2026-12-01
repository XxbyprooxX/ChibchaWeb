package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Distribuidor;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Pagador;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ListadoPagadores;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * CU-PAG-002 paso 3 «Mostrar listado de clientes y distribuidores» ({@code ServicioPagos.listarPagadores} del modelo
 * v15). Devuelve el nombre de usuario de cada Pagador: con él la pantalla encuentra su copia (G5).
 *
 * @trace CU-PAG-002 DA-PAG-002
 */
public class ListarPagadores {
    private final IRepositorioPersonas personas;

    public ListarPagadores(IRepositorioPersonas personas) {
        this.personas = Objects.requireNonNull(personas, "personas");
    }

    public ListadoPagadores ejecutar() {
        try {
            List<Pagador> pagadores = new ArrayList<>(personas.listarPorTipo(Cliente.class));
            pagadores.addAll(personas.listarPorTipo(Distribuidor.class));
            return ListadoPagadores.de(pagadores.stream().map(ListarPagadores::listado).toList());
        } catch (ErrorAccesoDatos e) {
            // @trace CU-PAG-002/FE-2: «Error al conectar a la base de datos».
            return ListadoPagadores.sinConexion(e.getMessage());
        }
    }

    private static ListadoPagadores.PagadorListado listado(Pagador p) {
        java.util.Map<String, java.math.BigDecimal> cupos = new java.util.HashMap<>();
        p.tarjetas().forEach((TarjetaCredito t) -> cupos.put(t.numero(), t.cupoDisponible()));
        return new ListadoPagadores.PagadorListado(p.cuenta().nombreUsuario(), cupos);
    }
}
