package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.ParametroSistema;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.CatalogoIncompleto;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioParametros;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoCargaInterfaz;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.OpcionAcceso;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoCargaInterfaz;

import java.util.List;
import java.util.Objects;

/**
 * CU-ACC-001 Cargar Interfaz. Tras «Carga interfaz de arranque» viene «Cargar Datos Iniciales De Empresa»: lee del
 * catálogo {@link ParametroSistema} los datos que usan los CU de acceso que extienden a ACC-001 y comprueba que sean
 * válidos (decisión S1 = a). Solo entonces devuelve las opciones de «Mostrar opciones de acceso».
 *
 * @trace CU-ACC-001 DA-ACC-001
 */
public class CargarInterfaz {
    /** Umbrales numéricos de la empresa que usan ACC-002, ACC-003, ACC-004 y ACC-006. */
    static final List<String> PARAMETROS_NUMERICOS = List.of(ParametroSistema.MAX_INTENTOS_SESION,
            ParametroSistema.MAX_ENVIOS_CODIGO, ParametroSistema.MAX_INTENTOS_CODIGO,
            ParametroSistema.VIGENCIA_TOKEN_MINUTOS);
    /** Opciones de acceso del DA, en el orden en que se muestran. */
    static final List<OpcionAcceso> OPCIONES = List.of(OpcionAcceso.INICIAR_SESION, OpcionAcceso.CREAR_PERFIL,
            OpcionAcceso.RECUPERAR_CONTRASENA);

    private final IRepositorioParametros parametros;

    public CargarInterfaz(IRepositorioParametros parametros) {
        this.parametros = Objects.requireNonNull(parametros, "parametros");
    }

    public ResultadoCargaInterfaz ejecutar() {
        try {
            cargarDatosInicialesDeEmpresa();
            return ResultadoCargaInterfaz.cargada(OPCIONES);
        } catch (CatalogoIncompleto e) {
            // @trace CU-ACC-001/FE-1 (S2 = a): faltan datos iniciales de la empresa o no son válidos.
            return ResultadoCargaInterfaz.fallo(CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS, e.getMessage());
        } catch (ErrorAccesoDatos e) {
            // @trace CU-ACC-001/FE-2 (S2 = a): «Error al conectar a la base de datos».
            return ResultadoCargaInterfaz.fallo(CodigoCargaInterfaz.ERROR_CONEXION_BD, e.getMessage());
        }
    }

    /** «Cargar Datos Iniciales De Empresa»: cada parámetro existe y los umbrales son números. */
    private void cargarDatosInicialesDeEmpresa() {
        PARAMETROS_NUMERICOS.forEach(codigo -> LectorParametros.entero(parametros, codigo));
        LectorParametros.texto(parametros, ParametroSistema.ROL_CLIENTE);
    }
}
