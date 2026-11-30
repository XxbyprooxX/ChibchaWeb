package edu.udistrital.ChibchaWeb.presentation.vistas.consultas;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioConsultas;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioConsultas.Criterio;
import edu.udistrital.ChibchaWeb.presentation.componentes.ModeloTabla;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Navegador;

import java.util.List;

/** CONS-002 Consultar Cliente (RF-12): filtros por ID, usuario/nickname, correo o teléfono. */
public class ConsultarClientePanel extends ConsultaPersonasPanel<Cliente> {
    public ConsultarClientePanel(Navegador nav) {
        super(nav, "Consultar Cliente", "CONS-002 · Vista básica y detallada de los clientes.", "CC",
                new Criterio[]{Criterio.TODOS, Criterio.IDENTIFICACION, Criterio.USUARIO, Criterio.CORREO,
                        Criterio.TELEFONO}, Cliente.class);
    }

    @Override
    protected ModeloTabla<Cliente> columnas() {
        return new ModeloTabla<Cliente>()
                .columna("Identificación", Cliente::getIdentificacion)
                .columna("Nombre", Cliente::getNombreCompleto)
                .columna("Usuario", Cliente::getNombreUsuario)
                .columna("Correo", Cliente::getCorreo)
                .columna("Teléfono", Cliente::getTelefono)
                .columna("Paquete", c -> c.getPlan() == null ? "—" : c.getPlan().getNombre());
    }

    @Override
    protected List<Cliente> consultar(ServicioConsultas.Criterio criterio, String valor) throws ExcepcionBaseDatos {
        return servicio.consultarClientes(criterio, valor);
    }

    @Override
    protected String nombrePlural() {
        return "clientes";
    }

    @Override
    protected Class<Cliente> tipoConsulta() {
        return Cliente.class;
    }
}
