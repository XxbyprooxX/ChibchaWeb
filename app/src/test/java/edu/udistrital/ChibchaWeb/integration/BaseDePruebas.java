package edu.udistrital.ChibchaWeb.integration;

import edu.udistrital.ChibchaWeb.App;
import edu.udistrital.ChibchaWeb.modelo.persistencia.config.UnidadPersistencia;
import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoCrearPerfil;
import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoVerificacionCorreo;
import edu.udistrital.ChibchaWeb.controlador.puertos.ServiciosPresentacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.DatosPerfil;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Direccion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Rol;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;
import jakarta.persistence.EntityManagerFactory;

import java.util.regex.Matcher;
import java.util.regex.Pattern;


/**
 * La app compuesta como en producción (Q1 = a del plan de ACC-004: PostgreSQL), pero en un esquema propio de cada
 * clase de prueba, que se crea vacío y se siembra con los datos iniciales. Sin PostgreSQL fallan (ver exigirBase).
 */
final class BaseDePruebas {
    private BaseDePruebas() {
    }

    static EntityManagerFactory fabrica(String esquema) {
        DatosInicialesDesdeGuiTest.exigirBase();
        return UnidadPersistencia.crear(esquema, "drop-and-create");
    }

    static ServiciosPresentacion servicios(EntityManagerFactory fabrica) {
        return App.componerServicios(fabrica);
    }

    /** Datos de un cliente nuevo como los llena el formulario de ACC-004. */
    static DatosPerfil datosCliente(String usuario, String correo, String identificacion, String clave) {
        AlmacenDatos almacen = AlmacenDatos.get();
        DatosPerfil d = new DatosPerfil();
        d.tipoIdentificacion = almacen.tiposIdentificacion.get(0);
        d.identificacion = identificacion;
        d.nombreCompleto = "Sofía Lara";
        d.correo = correo;
        d.telefono = "3105550000";
        d.direccion = new Direccion("Calle 100 # 10-10", "Bogotá", "Cundinamarca", "Colombia", "");
        d.nombreUsuario = usuario;
        d.credencial = clave;
        d.confirmacionCredencial = clave;
        d.incluyeCredencial = true;
        d.plan = almacen.planes.get(1);
        d.periodoPago = almacen.periodos.get(0);
        d.incluyeTarjeta = true;
        d.franquicia = almacen.franquicias.get(0);
        d.numeroTarjeta = "4111111111111111";
        d.nombreTitular = "SOFIA LARA";
        d.mesVencimiento = 12;
        d.anioVencimiento = 2030;
        d.codigoSeguridad = "123";
        return d;
    }

    /** Cliente nuevo por ACC-004 (PostgreSQL y espejo en la GUI), para no tocar las cuentas que usan otras pruebas. */
    static void registrarCliente(ServiciosPresentacion servicios, String usuario, String correo, String identificacion,
                                 String clave) throws Exception {
        DatosPerfil d = datosCliente(usuario, correo, identificacion, clave);
        PuertoCrearPerfil registro = servicios.crearPerfil();
        registro.nuevoRegistro();
        if (!registro.validar(d, Rol.CLIENTE, null).isValido()) {
            throw new AssertionError("datos de prueba no válidos");
        }
        PuertoVerificacionCorreo verificacion = servicios.verificacionCorreo(correo);
        Matcher m = Pattern.compile("\\b(\\d{6})\\b").matcher(verificacion.enviarCodigo().cuerpo);
        if (!m.find() || !verificacion.validar(m.group(1))) {
            throw new AssertionError("no se pudo verificar el correo de prueba");
        }
        registro.crearCliente(d);
    }
}
