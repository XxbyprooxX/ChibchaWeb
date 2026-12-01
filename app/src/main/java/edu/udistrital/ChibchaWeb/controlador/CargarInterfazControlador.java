package edu.udistrital.ChibchaWeb.controlador;

import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoCargarInterfaz;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoCargaInterfaz;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoCargaInterfaz;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.CargarInterfaz;

import java.util.Objects;

/**
 * Controlador de ACC-001: pide a la Capa de Servicios ({@link CargarInterfaz}) los datos iniciales de la empresa y
 * traduce el resultado a lo que entiende {@code VentanaPrincipal}.
 *
 * @trace CU-ACC-001 DA-ACC-001
 */
public class CargarInterfazControlador implements PuertoCargarInterfaz {
    static final String TITULO_INCOMPLETOS = "Los datos iniciales de la empresa están incompletos.\n";

    private final CargarInterfaz cargarInterfaz;

    public CargarInterfazControlador(CargarInterfaz cargarInterfaz) {
        this.cargarInterfaz = Objects.requireNonNull(cargarInterfaz, "cargarInterfaz");
    }

    @Override
    public void cargarInterfaz() throws ExcepcionBaseDatos, ExcepcionNegocio {
        ResultadoCargaInterfaz r = cargarInterfaz.ejecutar();
        if (r.codigo() == CodigoCargaInterfaz.ERROR_CONEXION_BD) {
            throw new ExcepcionBaseDatos(r.mensaje());
        }
        if (r.codigo() == CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS) {
            throw new ExcepcionNegocio(TITULO_INCOMPLETOS + r.mensaje());
        }
    }
}
