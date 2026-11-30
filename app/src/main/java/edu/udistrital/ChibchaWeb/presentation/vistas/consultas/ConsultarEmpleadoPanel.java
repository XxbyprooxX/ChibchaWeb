package edu.udistrital.ChibchaWeb.presentation.vistas.consultas;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Empleado;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioConsultas;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioConsultas.Criterio;
import edu.udistrital.ChibchaWeb.presentation.componentes.ModeloTabla;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Navegador;

import java.util.List;

/** CONS-004 Consultar Empleado (RF-14): filtros por cédula, usuario/nickname, correo o teléfono. */
public class ConsultarEmpleadoPanel extends ConsultaPersonasPanel<Empleado> {
    public ConsultarEmpleadoPanel(Navegador nav) {
        super(nav, "Consultar Empleado", "CONS-004 · Vista básica y detallada de los empleados.", "CE",
                new Criterio[]{Criterio.TODOS, Criterio.IDENTIFICACION, Criterio.USUARIO, Criterio.CORREO,
                        Criterio.TELEFONO}, Empleado.class);
    }

    @Override
    protected ModeloTabla<Empleado> columnas() {
        return new ModeloTabla<Empleado>()
                .columna("ID", Empleado::getCodigoEmpleado)
                .columna("Cédula", Empleado::getIdentificacion)
                .columna("Nombre", Empleado::getNombreCompleto)
                .columna("Usuario", Empleado::getNombreUsuario)
                .columna("Correo", Empleado::getCorreo)
                .columna("Área", e -> e.getArea().getNombre());
    }

    @Override
    protected List<Empleado> consultar(ServicioConsultas.Criterio criterio, String valor) throws ExcepcionBaseDatos {
        return servicio.consultarEmpleados(criterio, valor);
    }

    @Override
    protected String nombrePlural() {
        return "empleados";
    }

    @Override
    protected Class<Empleado> tipoConsulta() {
        return Empleado.class;
    }
}
