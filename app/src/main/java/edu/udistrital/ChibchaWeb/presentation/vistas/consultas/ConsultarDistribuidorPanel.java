package edu.udistrital.ChibchaWeb.presentation.vistas.consultas;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Distribuidor;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioConsultas;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioConsultas.Criterio;
import edu.udistrital.ChibchaWeb.presentation.componentes.Insignia;
import edu.udistrital.ChibchaWeb.presentation.componentes.ModeloTabla;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Navegador;

import java.util.List;

/** CONS-003 Consultar Distribuidor (RF-13). */
public class ConsultarDistribuidorPanel extends ConsultaPersonasPanel<Distribuidor> {
    public ConsultarDistribuidorPanel(Navegador nav) {
        super(nav, "Consultar Distribuidor", "CONS-003 · Vista básica y detallada de los distribuidores.", "CD",
                new Criterio[]{Criterio.TODOS, Criterio.IDENTIFICACION, Criterio.USUARIO, Criterio.CORREO,
                        Criterio.TELEFONO}, Distribuidor.class);
    }

    @Override
    protected ModeloTabla<Distribuidor> columnas() {
        return new ModeloTabla<Distribuidor>()
                .columna("ID", Distribuidor::getCodigoDistribuidor)
                .columna("NIT", Distribuidor::getIdentificacion)
                .columna("Razón social", Distribuidor::getNombreCompleto)
                .columna("Usuario", Distribuidor::getNombreUsuario)
                .columna("Correo", Distribuidor::getCorreo)
                .columna("Categoría", d -> new Insignia(d.getCategoria().getNombre(),
                        Insignia.tonoPara(d.getCategoria().getNombre())));
    }

    @Override
    protected List<Distribuidor> consultar(ServicioConsultas.Criterio criterio, String valor) throws ExcepcionBaseDatos {
        return servicio.consultarDistribuidores(criterio, valor);
    }

    @Override
    protected String nombrePlural() {
        return "distribuidores";
    }

    @Override
    protected Class<Distribuidor> tipoConsulta() {
        return Distribuidor.class;
    }
}
