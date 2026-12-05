package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.ParametroSistema;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.CatalogoIncompleto;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioParametros;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioRoles;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoCargaInterfaz;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoCargaInterfaz;

import java.util.List;
import java.util.Objects;

/**
 * CU-ACC-001 Cargar Interfaz. Tras «Carga interfaz de arranque» viene «Cargar Datos Iniciales De Empresa»: lee del
 * catálogo {@link ParametroSistema} los datos que usan los CU de acceso que extienden a ACC-001 y comprueba que sean
 * válidos (decisión S1 = a): los umbrales son enteros positivos y el rol de los clientes nuevos existe. Solo entonces
 * la pantalla muestra las opciones de acceso («Mostrar opciones de acceso», {@code InicioAccesoPanel}).
 *
 * @trace CU-ACC-001 DA-ACC-001
 */
public class ServicioCargarInterfaz implements CargarInterfaz {
    /** Umbrales numéricos de la empresa que usan ACC-002, ACC-003, ACC-004 y ACC-006. */
    static final List<String> PARAMETROS_NUMERICOS = List.of(ParametroSistema.MAX_INTENTOS_SESION,
            ParametroSistema.MAX_ENVIOS_CODIGO, ParametroSistema.MAX_INTENTOS_CODIGO,
            ParametroSistema.VIGENCIA_TOKEN_MINUTOS);

    private final IRepositorioParametros parametros;
    private final IRepositorioRoles roles;

    public ServicioCargarInterfaz(IRepositorioParametros parametros, IRepositorioRoles roles) {
        this.parametros = Objects.requireNonNull(parametros, "parametros");
        this.roles = Objects.requireNonNull(roles, "roles");
    }

    @Override
    public ResultadoCargaInterfaz cargarInterfaz() {
        try {
            cargarDatosInicialesDeEmpresa();
            return ResultadoCargaInterfaz.cargada();
        } catch (CatalogoIncompleto e) {
            // @trace CU-ACC-001/FE-1 (S2 = a): faltan datos iniciales de la empresa o no son válidos.
            return ResultadoCargaInterfaz.fallo(CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS, e.getMessage());
        } catch (ErrorAccesoDatos e) {
            // @trace CU-ACC-001/FE-2 (S2 = a): «Error al conectar a la base de datos».
            return ResultadoCargaInterfaz.fallo(CodigoCargaInterfaz.ERROR_CONEXION_BD, e.getMessage());
        }
    }

    /** «Cargar Datos Iniciales De Empresa»: cada umbral es un entero positivo y el rol de los clientes nuevos existe. */
    private void cargarDatosInicialesDeEmpresa() {
        for (String codigo : PARAMETROS_NUMERICOS) {
            if (LectorParametros.entero(parametros, codigo) <= 0) {
                throw new CatalogoIncompleto("El parámetro " + codigo + " debe ser un número mayor que cero.");
            }
        }
        String rolCliente = LectorParametros.texto(parametros, ParametroSistema.ROL_CLIENTE);
        if (roles.buscarPorCodigo(rolCliente).isEmpty()) {
            throw new CatalogoIncompleto("El rol " + rolCliente + " del parámetro " + ParametroSistema.ROL_CLIENTE
                    + " no existe.");
        }
    }
}
