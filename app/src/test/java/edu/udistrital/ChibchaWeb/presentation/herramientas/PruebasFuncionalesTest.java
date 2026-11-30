package edu.udistrital.ChibchaWeb.presentation.herramientas;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.*;
import edu.udistrital.ChibchaWeb.presentation.componentes.ComparadorCeldas;
import edu.udistrital.ChibchaWeb.presentation.componentes.Insignia;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas funcionales sin interfaz gráfica de la capa de servicios simulada y de las utilidades de la UI
 * (heredadas de chibchaweb-gui; red de seguridad de la migración, ADR-003).
 * Se ejecuta con {@code gradlew.bat test} (sin pantalla: java.awt.headless=true en build.gradle).
 * Falla si alguna verificación no se cumple y lista sus nombres.
 */
class PruebasFuncionalesTest {
    private static int correctas;
    private static final List<String> fallidas = new ArrayList<>();

    private static void verificar(String nombre, boolean condicion) {
        if (condicion) {
            correctas++;
        } else {
            fallidas.add(nombre);
        }
    }

    @Test
    void lasVerificacionesFuncionalesDeLaGuiPasan() throws Exception {
        AlmacenDatos al = AlmacenDatos.get();
        ServicioAutenticacion auth = new ServicioAutenticacion();

        // ACC-002 Iniciar sesión
        try {
            auth.iniciarSesion("admin", "malo".toCharArray());
            verificar("login con clave errada es rechazado", false);
        } catch (ExcepcionNegocio e) {
            verificar("login con clave errada es rechazado", true);
        }
        Usuario u = auth.iniciarSesion("admin", AlmacenDatos.CLAVE_DEMO.toCharArray());
        verificar("login admin", u.getRol() == Rol.ADMINISTRADOR && Sesion.activa());
        verificar("login exitoso reinicia intentos", u.getIntentosFallidos() == 0);

        // Bloqueo tras 5 intentos
        for (int i = 0; i < ServicioAutenticacion.MAX_INTENTOS; i++) {
            try {
                auth.iniciarSesion("asuarez", "x".toCharArray());
            } catch (ExcepcionNegocio e) {
                // Se esperan los rechazos sucesivos.
            }
        }
        verificar("cuenta bloqueada tras 5 intentos",
                al.buscarUsuario("asuarez").orElseThrow().getEstadoCuenta() == EstadoCuenta.BLOQUEADA);

        // ACC-005 Validar datos + EMP-002
        DatosPerfil d = new DatosPerfil();
        d.tipoIdentificacion = al.tiposIdentificacion.get(0);
        d.identificacion = "1012345678";
        d.nombreCompleto = "Prueba Uno";
        d.correo = "prueba@chibchaweb.co";
        d.telefono = "3001234567";
        d.nombreUsuario = "prueba1";
        d.credencial = "Tmp#2026ab";
        d.confirmacionCredencial = d.credencial;
        d.incluyeCredencial = true;
        d.codigoEmpleado = "EMP-099";
        d.area = al.area("SOP");
        ValidadorDatos v = new ValidadorDatos();
        verificar("valida empleado correcto", v.validar(d, Rol.SOPORTE, null).isValido());
        Empleado e = new ServicioPerfiles().crearEmpleado(d);
        verificar("empleado de soporte queda en nivel 1 con rol SOPORTE",
                e.getNivelSoporte().getNumero() == 1 && e.getUsuario().getRol() == Rol.SOPORTE);
        verificar("duplicado detectado",
                v.validar(d, Rol.SOPORTE, null).getCodigo() == CodigoResultadoValidacion.DATOS_YA_REGISTRADOS);
        d.codigoEmpleado = "E-1";
        verificar("estructura inválida detectada",
                v.validar(d, Rol.SOPORTE, e).getCodigo() == CodigoResultadoValidacion.ESTRUCTURA_NO_VALIDA);

        // Tarjeta de crédito
        DatosPerfil c = new DatosPerfil();
        c.franquicia = al.franquicia("VISA");
        c.numeroTarjeta = "4111 1111 1111 1111";
        c.nombreTitular = "X";
        c.mesVencimiento = 12;
        c.anioVencimiento = 2030;
        c.codigoSeguridad = "123";
        verificar("VISA válida", v.validarTarjeta(c) == null);
        c.numeroTarjeta = "4111111111111112";
        verificar("dígito de control (Luhn) inválido", v.validarTarjeta(c) != null);
        c.numeroTarjeta = "5500000000000004";
        verificar("prefijo de otra franquicia", v.validarTarjeta(c) != null);

        // DIST-005/006/007
        ServicioComisiones sc = new ServicioComisiones();
        ServicioComisiones.DetalleComision det = sc.calcular(al.distribuidores.get(0));
        verificar("más de 100 ventas activas = Premium 15 %", det.categoria.getCodigo().equals("PREMIUM")
                && det.porcentaje.compareTo(new BigDecimal("15")) == 0);
        verificar("comisión = 15 % de la base",
                det.comision.compareTo(det.totalVentas.multiply(new BigDecimal("0.15")).setScale(0)) == 0);
        verificar("hasta 100 ventas activas = Básico", sc.calcular(al.distribuidores.get(1)).categoria.getCodigo().equals("BASICO"));
        verificar("valor en letras", NumeroEnLetras.convertir(2187000).equals("dos millones ciento ochenta y siete mil")
                && NumeroEnLetras.convertir(1_001_100).equals("un millón mil cien")
                && NumeroEnLetras.convertir(21000).equals("veintiún mil"));

        // CONS-002 restricción por rol
        Sesion.iniciar(al.clientes.get(0).getUsuario());
        List<Cliente> propios = new ServicioConsultas().consultarClientes(ServicioConsultas.Criterio.TODOS, "");
        verificar("el cliente solo ve su propio perfil", propios.size() == 1 && propios.get(0) == al.clientes.get(0));

        // TCK-002/004/005
        ServicioSoporte ss = new ServicioSoporte();
        Ticket t = ss.generarTicket(al.clientes.get(0), al.clientes.get(0).getSitiosWeb().get(0), "t", "a", "b",
                LocalDateTime.now().minusHours(1));
        verificar("ticket nuevo en nivel 1 y pendiente",
                t.getNivelActual().getNumero() == 1 && t.getEstado() == EstadoTicket.PENDIENTE);
        ss.escalar(t, al.nivel(3));
        try {
            ss.escalar(t, al.nivel(2));
            verificar("no se puede escalar a un nivel inferior", false);
        } catch (ExcepcionNegocio ex) {
            verificar("no se puede escalar a un nivel inferior", true);
        }
        ss.resolver(t, "ok", EstadoTicket.RESUELTO);
        verificar("ticket resuelto", t.getEstado() == EstadoTicket.RESUELTO);

        // DOM-002
        ServicioDominios sd = new ServicioDominios();
        verificar("URL inválida y repetida detectadas",
                !sd.validarSolicitud("1020304050", List.of("www.a.co", "mal url", "www.a.co")).isEmpty());
        SolicitudDominio s = sd.solicitarRegistro(al.clientes.get(0), "1020304050",
                List.of("www.uno.co", "www.dos.co", "www.tres.co"));
        verificar("XML generado con las 3 opciones", s.getContenidoXml().contains("<opcion prioridad=\"3\">www.tres.co</opcion>"));
        verificar("solicitud semilla tiene XML", !al.solicitudesDominio.get(al.solicitudesDominio.size() - 1)
                .getContenidoXml().isEmpty());

        // ACC-003 Recuperar contraseña (también desbloquea)
        String token = auth.solicitarRecuperacion("asuarez");
        auth.cambiarContrasena(token, "Nueva#2026x".toCharArray(), "Nueva#2026x".toCharArray());
        verificar("login con la nueva clave tras recuperación",
                auth.iniciarSesion("asuarez", "Nueva#2026x".toCharArray()) != null);

        // ACC-006 Verificación en dos pasos
        ServicioVerificacionCorreo vc = new ServicioVerificacionCorreo("a@b.co");
        NotificadorCorreo.CorreoEnviado correo = vc.enviarCodigo();
        String codigo = correo.cuerpo.replaceAll("\\D+", " ").trim().split(" ")[0];
        verificar("código incorrecto rechazado", !vc.validar("000000") || codigo.equals("000000"));
        verificar("código correcto aceptado", vc.validar(codigo));

        // PAG-002
        Sesion.iniciar(al.empleados.get(0).getUsuario());
        Cargo cg = new ServicioPagos().cargarPago(al.clientes.get(2), al.clientes.get(2).getTarjetaPredeterminada(),
                new BigDecimal("999999999"), "x", "y");
        verificar("cargo sin cupo es rechazado", cg.getEstado() == EstadoCargo.RECHAZADO);
        verificar("monto con miles", Formatos.parsearMonto("150.000").compareTo(new BigDecimal("150000")) == 0);
        verificar("monto con miles y decimales", Formatos.parsearMonto("$ 150.000,50").compareTo(new BigDecimal("150000.50")) == 0);
        verificar("monto con punto decimal", Formatos.parsearMonto("150000.50").compareTo(new BigDecimal("150000.50")) == 0);
        try {
            Formatos.parsearMonto("abc");
            verificar("monto inválido rechazado", false);
        } catch (NumberFormatException ex) {
            verificar("monto inválido rechazado", true);
        }

        // Ordenamiento de tablas
        ComparadorCeldas cmp = new ComparadorCeldas();
        verificar("fechas ordenadas cronológicamente", cmp.compare("02/01/2026", "31/12/2025") > 0);
        verificar("montos ordenados por valor", cmp.compare("$ 25.000", "$ 459.000") < 0);
        verificar("códigos en orden natural", cmp.compare("SOL-9", "SOL-10") < 0);
        verificar("insignias por texto", cmp.compare(new Insignia("Aprobado", Insignia.Tono.EXITO),
                new Insignia("Rechazado", Insignia.Tono.ERROR)) < 0);

        // Migración: escritura concurrente segura
        List<Thread> hilos = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            Thread h = new Thread(() -> {
                for (int k = 0; k < 200; k++) {
                    al.lotesMigracion.add(0, new LoteMigracion(al.siguienteId(), LocalDateTime.now(), "prueba"));
                }
            });
            hilos.add(h);
            h.start();
        }
        int recorridos = 0;
        while (hilos.stream().anyMatch(Thread::isAlive)) {
            for (LoteMigracion l : al.lotesMigracion) {
                recorridos += l.getId() > 0 ? 1 : 0;
            }
        }
        for (Thread h : hilos) {
            h.join();
        }
        verificar("lotes de migración sin ConcurrentModification", al.lotesMigracion.size() == 800 && recorridos >= 0);

        assertTrue(fallidas.isEmpty(), "Correctas=" + correctas + " Fallidas=" + fallidas);
    }
}
