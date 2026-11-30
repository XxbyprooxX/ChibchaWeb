package edu.udistrital.ChibchaWeb.presentation.navegacion;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Modulo;

/** Identificadores de todas las vistas registradas en el CardLayout de la aplicación. */
public final class Rutas {
    public static final String INICIO = "inicio";

    public static final String CLIENTES = "clientes";
    public static final String CLI_MODIFICAR = "clientes/modificar";
    public static final String CLI_ORDENAR_ELIMINACION = "clientes/ordenar-eliminacion";
    public static final String CLI_SOLICITUDES = "clientes/solicitudes-eliminacion";

    public static final String EMPLEADOS = "empleados";
    public static final String EMP_CREAR = "empleados/crear";
    public static final String EMP_MODIFICAR = "empleados/modificar";
    public static final String EMP_ELIMINAR = "empleados/eliminar";

    public static final String DISTRIBUIDORES = "distribuidores";
    public static final String DIST_CREAR = "distribuidores/crear";
    public static final String DIST_MODIFICAR = "distribuidores/modificar";
    public static final String DIST_ELIMINAR = "distribuidores/eliminar";
    public static final String DIST_CHEQUES = "distribuidores/cheques";

    public static final String CONSULTAS = "consultas";
    public static final String CONS_CLIENTES = "consultas/clientes";
    public static final String CONS_DISTRIBUIDORES = "consultas/distribuidores";
    public static final String CONS_EMPLEADOS = "consultas/empleados";

    public static final String PAGOS = "pagos";
    public static final String PAG_CARGAR = "pagos/cargar";
    public static final String PAG_HISTORIAL = "pagos/historial";

    public static final String DOMINIOS = "dominios";
    public static final String DOM_REGISTRO = "dominios/registro";
    public static final String DOM_TRANSFERIR = "dominios/transferir";
    public static final String DOM_SOLICITUDES = "dominios/solicitudes";

    public static final String SOPORTE = "soporte";
    public static final String TCK_GENERAR = "soporte/generar";
    public static final String TCK_CONSULTAR = "soporte/consultar";
    public static final String TCK_MIS_TICKETS = "soporte/mis-tickets";

    public static final String MIGRACION = "migracion";
    public static final String MIG_MIGRAR = "migracion/migrar";
    public static final String MIG_VERIFICAR = "migracion/verificar";

    private Rutas() {
    }

    public static Modulo moduloDe(String ruta) {
        String raiz = ruta.contains("/") ? ruta.substring(0, ruta.indexOf('/')) : ruta;
        return Modulo.valueOf(raiz.toUpperCase());
    }

    public static String rutaDe(Modulo m) {
        return m.name().toLowerCase();
    }
}
