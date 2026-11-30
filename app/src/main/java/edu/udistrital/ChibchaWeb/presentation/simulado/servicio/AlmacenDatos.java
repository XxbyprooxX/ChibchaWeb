package edu.udistrital.ChibchaWeb.presentation.simulado.servicio;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Almacén en memoria que simula la base de datos (repositorios SQL del modelo de persistencia).
 * Ejecutar con -Dchibchaweb.simularErrorBD=true para probar los flujos de "error de base de datos".
 */
public final class AlmacenDatos {
    public static final String CLAVE_DEMO = "Chibcha2026*";
    private static final AlmacenDatos INSTANCIA = new AlmacenDatos();

    private final AtomicLong secuencia = new AtomicLong(100);
    private final AtomicLong secuenciaCheque = new AtomicLong(5000);

    public final List<Usuario> usuarios = new ArrayList<>();
    public final List<Cliente> clientes = new ArrayList<>();
    public final List<Empleado> empleados = new ArrayList<>();
    public final List<Distribuidor> distribuidores = new ArrayList<>();
    public final List<SolicitudEliminacion> solicitudesEliminacion = new ArrayList<>();
    public final List<Cargo> cargos = new ArrayList<>();
    public final List<ChequeComision> cheques = new ArrayList<>();
    public final List<SolicitudDominio> solicitudesDominio = new ArrayList<>();
    public final List<Ticket> tickets = new ArrayList<>();
    public final List<LoteMigracion> lotesMigracion = new CopyOnWriteArrayList<>();

    public final List<TipoIdentificacion> tiposIdentificacion = List.of(
            new TipoIdentificacion("CC", "Cédula de ciudadanía", "\\d+", 6, 10),
            new TipoIdentificacion("NIT", "NIT", "\\d{9}(-\\d)?", 9, 11),
            new TipoIdentificacion("CE", "Cédula de extranjería", "[A-Za-z0-9]+", 6, 12));
    public final List<PlanHosting> planes = List.of(
            new PlanHosting("PLATA", "Plata", "1 sitio · 10 GB SSD · 5 cuentas de correo", new BigDecimal("25000")),
            new PlanHosting("ORO", "Oro", "5 sitios · 50 GB SSD · 25 cuentas de correo", new BigDecimal("45000")),
            new PlanHosting("PLATINO", "Platino", "Sitios ilimitados · 200 GB SSD · correo ilimitado", new BigDecimal("80000")));
    public final List<PeriodoPago> periodos = List.of(
            new PeriodoPago("MEN", "Mensual", 1, BigDecimal.ZERO),
            new PeriodoPago("TRI", "Trimestral", 3, new BigDecimal("5")),
            new PeriodoPago("SEM", "Semestral", 6, new BigDecimal("10")),
            new PeriodoPago("ANU", "Anual", 12, new BigDecimal("15")));
    public final List<FranquiciaTarjeta> franquicias = List.of(
            new FranquiciaTarjeta("VISA", "VISA", new int[]{13, 16, 19}, 3, new String[]{"4"}),
            new FranquiciaTarjeta("MASTERCARD", "MASTERCARD", new int[]{16}, 3,
                    new String[]{"51", "52", "53", "54", "55", "22", "23", "24", "25", "26", "27"}),
            new FranquiciaTarjeta("DINERS", "DINERS", new int[]{14}, 3,
                    new String[]{"300", "301", "302", "303", "304", "305", "36", "38", "39"}));
    public final List<AreaEmpleado> areas = List.of(
            new AreaEmpleado("FAC", "Facturación y Pagos", Rol.EMPLEADO),
            new AreaEmpleado("RRHH", "Recursos Humanos", Rol.RRHH),
            new AreaEmpleado("SOP", "Soporte Técnico", Rol.SOPORTE));
    public final List<CategoriaDistribuidor> categorias = List.of(
            new CategoriaDistribuidor("BASICO", "Básico", new BigDecimal("10"), 0, 100),
            new CategoriaDistribuidor("PREMIUM", "Premium", new BigDecimal("15"), 101, Integer.MAX_VALUE));
    public final List<NivelSoporte> niveles = List.of(
            new NivelSoporte(1, "Mesa de ayuda: diagnóstico inicial"),
            new NivelSoporte(2, "Soporte especializado de hosting"),
            new NivelSoporte(3, "Ingeniería de infraestructura"));

    private AlmacenDatos() {
        sembrarDatos();
    }

    public static AlmacenDatos get() {
        return INSTANCIA;
    }

    public long siguienteId() {
        return secuencia.incrementAndGet();
    }

    public String siguienteNumeroCheque() {
        return "CHQ-" + secuenciaCheque.incrementAndGet();
    }

    /** Simula la verificación de la conexión con la base de datos. */
    public void verificarConexion() throws ExcepcionBaseDatos {
        if (Boolean.getBoolean("chibchaweb.simularErrorBD")) {
            throw new ExcepcionBaseDatos("No fue posible establecer conexión con la base de datos.");
        }
    }

    public Optional<Usuario> buscarUsuario(String nombreUsuarioOCorreo) {
        String v = nombreUsuarioOCorreo == null ? "" : nombreUsuarioOCorreo.trim();
        return usuarios.stream().filter(u -> u.getNombreUsuario().equalsIgnoreCase(v)
                || (u.getPersona() != null && v.equalsIgnoreCase(u.getPersona().getCorreo()))).findFirst();
    }

    public List<Persona> todasLasPersonas() {
        List<Persona> todas = new ArrayList<>();
        todas.addAll(clientes);
        todas.addAll(empleados);
        todas.addAll(distribuidores);
        usuarios.stream().filter(u -> u.getRol() == Rol.ADMINISTRADOR && u.getPersona() != null)
                .forEach(u -> todas.add(u.getPersona()));
        return todas;
    }

    public CategoriaDistribuidor categoria(String codigo) {
        return categorias.stream().filter(c -> c.getCodigo().equals(codigo)).findFirst().orElseThrow();
    }

    public NivelSoporte nivel(int numero) {
        return niveles.stream().filter(n -> n.getNumero() == numero).findFirst().orElseThrow();
    }

    public AreaEmpleado area(String codigo) {
        return areas.stream().filter(a -> a.getCodigo().equals(codigo)).findFirst().orElseThrow();
    }

    public FranquiciaTarjeta franquicia(String codigo) {
        return franquicias.stream().filter(f -> f.getCodigo().equals(codigo)).findFirst().orElseThrow();
    }

    public Usuario registrarUsuario(String nombreUsuario, String clave, Rol rol, Persona persona) {
        Usuario u = new Usuario(siguienteId(), nombreUsuario, Seguridad.hash(clave), rol);
        u.setPersona(persona);
        u.setCorreoVerificado(true);
        persona.setUsuario(u);
        usuarios.add(u);
        return u;
    }

    private void completarPersona(Persona p, String tipoId, String identificacion, String nombre, String correo,
                                  String telefono, Direccion direccion) {
        p.setTipoIdentificacion(tiposIdentificacion.stream()
                .filter(t -> t.getCodigo().equals(tipoId)).findFirst().orElseThrow());
        p.setIdentificacion(identificacion);
        p.setNombreCompleto(nombre);
        p.setCorreo(correo);
        p.setTelefono(telefono);
        p.setDireccion(direccion);
    }

    private Cliente nuevoCliente(String usuario, String id, String nombre, String correo, String tel, String ciudad,
                                 String depto, int plan, int periodo, String tarjeta, String franquicia) {
        Cliente c = new Cliente(siguienteId());
        completarPersona(c, "CC", id, nombre, correo, tel,
                new Direccion("Calle " + (10 + clientes.size() * 7) + " # " + (20 + clientes.size()) + "-15", ciudad,
                        depto, "Colombia", "110111"));
        c.setPlan(planes.get(plan));
        c.setPeriodoPago(periodos.get(periodo));
        c.getTarjetas().add(new TarjetaCredito(siguienteId(), tarjeta, nombre.toUpperCase(), 8, 2029, "123",
                franquicia(franquicia), new BigDecimal("3500000")));
        String slug = nombre.toLowerCase().split(" ")[0] + (clientes.size() + 1);
        String url = "www." + slug + ".com.co";
        c.getSitiosWeb().add(new SitioWeb(siguienteId(), "Sitio de " + nombre.split(" ")[0], url, c.getPlan(),
                c.getPeriodoPago(), LocalDate.now().minusMonths(6 + clientes.size())));
        c.getDominios().add(new Dominio(url, LocalDate.now().minusMonths(6), LocalDate.now().plusMonths(6),
                TipoSolicitudDominio.REGISTRO));
        registrarUsuario(usuario, CLAVE_DEMO, Rol.CLIENTE, c);
        clientes.add(c);
        return c;
    }

    private Empleado nuevoEmpleado(String usuario, String codigo, String id, String nombre, String correo,
                                   String tel, String area, Integer nivel) {
        Empleado e = new Empleado(siguienteId());
        completarPersona(e, "CC", id, nombre, correo, tel,
                new Direccion("Carrera 7 # 71-21", "Bogotá", "Cundinamarca", "Colombia", "110231"));
        e.setCodigoEmpleado(codigo);
        e.setArea(area(area));
        if (nivel != null) {
            e.setNivelSoporte(nivel(nivel));
        }
        registrarUsuario(usuario, CLAVE_DEMO, e.getArea().getRolAsociado(), e);
        empleados.add(e);
        return e;
    }

    private Distribuidor nuevoDistribuidor(String usuario, String codigo, String nit, String nombre, String correo,
                                           String tel, String ciudad, int ventasActivas, int ventasInactivas) {
        Distribuidor d = new Distribuidor(siguienteId());
        completarPersona(d, "NIT", nit, nombre, correo, tel,
                new Direccion("Avenida 68 # 13-" + (40 + distribuidores.size()), ciudad, "Cundinamarca",
                        "Colombia", "110911"));
        d.setCodigoDistribuidor(codigo);
        d.getTarjetas().add(new TarjetaCredito(siguienteId(), "5105105105105100", nombre.toUpperCase(), 11, 2030,
                "456", franquicia("MASTERCARD"), new BigDecimal("12000000")));
        for (int i = 0; i < ventasActivas + ventasInactivas; i++) {
            PlanHosting plan = planes.get(i % planes.size());
            d.getVentas().add(new Venta(siguienteId(), LocalDate.now().minusDays(i * 2L + 1),
                    plan.getPrecioMensual().multiply(BigDecimal.valueOf(1 + i % 3)),
                    i < ventasActivas ? EstadoVenta.ACTIVA : EstadoVenta.INACTIVA, plan,
                    "Cliente referido " + (i + 1)));
        }
        d.setCategoria(d.getVentasActivas() > 100 ? categoria("PREMIUM") : categoria("BASICO"));
        registrarUsuario(usuario, CLAVE_DEMO, Rol.DISTRIBUIDOR, d);
        distribuidores.add(d);
        return d;
    }

    private void sembrarDatos() {
        Empleado admin = new Empleado(siguienteId());
        completarPersona(admin, "CC", "1000000001", "Administrador ChibchaWeb", "admin@chibchaweb.co",
                "6015550000", new Direccion("Calle 100 # 8A-55", "Bogotá", "Cundinamarca", "Colombia", "110111"));
        admin.setCodigoEmpleado("ADM-001");
        registrarUsuario("admin", CLAVE_DEMO, Rol.ADMINISTRADOR, admin);

        Cliente c1 = nuevoCliente("cliente", "1020304050", "Laura Gómez Pardo", "laura.gomez@correo.co",
                "3104567890", "Bogotá", "Cundinamarca", 1, 3, "4111111111111111", "VISA");
        Cliente c2 = nuevoCliente("jrodriguez", "79865432", "Julián Rodríguez", "julian.rodriguez@correo.co",
                "3157894561", "Medellín", "Antioquia", 0, 0, "5500000000000004", "MASTERCARD");
        Cliente c3 = nuevoCliente("mcastro", "52123987", "María Fernanda Castro", "mfcastro@correo.co",
                "3001237890", "Cali", "Valle del Cauca", 2, 2, "30569309025904", "DINERS");
        nuevoCliente("pmendoza", "1098765432", "Pedro Mendoza", "pedro.mendoza@correo.co",
                "3209876543", "Bucaramanga", "Santander", 0, 1, "4012888888881881", "VISA");
        nuevoCliente("asuarez", "1032456789", "Ana Suárez Rey", "ana.suarez@correo.co",
                "3112223344", "Tunja", "Boyacá", 1, 0, "4222222222222", "VISA");

        nuevoEmpleado("empleado", "EMP-010", "80123456", "Carlos Herrera", "carlos.herrera@chibchaweb.co",
                "3011112233", "FAC", null);
        nuevoEmpleado("rrhh", "EMP-020", "52987654", "Diana Morales", "diana.morales@chibchaweb.co",
                "3022223344", "RRHH", null);
        Empleado s1 = nuevoEmpleado("soporte", "EMP-030", "1015432198", "Santiago Pérez",
                "santiago.perez@chibchaweb.co", "3033334455", "SOP", 1);
        nuevoEmpleado("soporte2", "EMP-031", "1015432199", "Valentina Ríos", "valentina.rios@chibchaweb.co",
                "3044445566", "SOP", 2);
        nuevoEmpleado("cmartinez", "EMP-011", "79456123", "Camilo Martínez", "camilo.martinez@chibchaweb.co",
                "3055556677", "FAC", null);

        nuevoDistribuidor("distribuidor", "DIS-001", "900123456-7", "Distribuidores Andinos SAS",
                "contacto@andinos.co", "6017001234", "Bogotá", 124, 9);
        nuevoDistribuidor("redsur", "DIS-002", "900654321-1", "Red Hosting del Sur Ltda",
                "ventas@redsur.co", "6027004321", "Pasto", 37, 4);
        nuevoDistribuidor("webcaribe", "DIS-003", "901222333-4", "WebCaribe Soluciones",
                "info@webcaribe.co", "6057002222", "Barranquilla", 88, 12);

        SolicitudEliminacion se = new SolicitudEliminacion(siguienteId(), c2, LocalDateTime.now().minusDays(2),
                "El cliente ya no requiere el servicio de hosting.");
        solicitudesEliminacion.add(se);

        Ticket t1 = new Ticket(siguienteId(), "El sitio no carga después de actualizar plugins",
                "1. Ingresé al panel de administración.\n2. Actualicé tres plugins.\n3. Recargué el sitio.",
                "Error 500 - Internal Server Error en todas las páginas.",
                LocalDateTime.now().minusDays(1).withHour(9).withMinute(30), LocalDateTime.now().minusDays(1),
                c1, c1.getSitiosWeb().get(0), nivel(1));
        Ticket t2 = new Ticket(siguienteId(), "Certificado SSL vencido",
                "Abrí el sitio desde el navegador como lo hago normalmente.",
                "El navegador muestra 'La conexión no es privada'.",
                LocalDateTime.now().minusDays(3).withHour(14).withMinute(5), LocalDateTime.now().minusDays(3),
                c3, c3.getSitiosWeb().get(0), nivel(2));
        Ticket t3 = new Ticket(siguienteId(), "Correos no llegan a la bandeja",
                "Envié correos de prueba desde Gmail a mi cuenta corporativa.",
                "Los correos rebotan con el mensaje 'mailbox unavailable'.",
                LocalDateTime.now().minusDays(6).withHour(11).withMinute(0), LocalDateTime.now().minusDays(6),
                c1, c1.getSitiosWeb().get(0), nivel(1));
        t3.setEstado(EstadoTicket.RESUELTO);
        t3.setSolucion("Se recreó el buzón y se corrigieron los registros MX del dominio.");
        t3.setFechaResolucion(LocalDateTime.now().minusDays(5));
        t3.setAtendidoPor(s1);
        tickets.add(t1);
        tickets.add(t2);
        tickets.add(t3);

        cargos.add(new Cargo(siguienteId(), LocalDateTime.now().minusDays(10), new BigDecimal("459000"),
                "Renovación anual plan Oro", EstadoCargo.APROBADO, "AUT-" + Seguridad.codigoNumerico(6), c1,
                c1.getTarjetaPredeterminada(), "Carlos Herrera"));
        cargos.add(new Cargo(siguienteId(), LocalDateTime.now().minusDays(4), new BigDecimal("25000"),
                "Mensualidad plan Plata", EstadoCargo.RECHAZADO, "", c2, c2.getTarjetaPredeterminada(),
                "Carlos Herrera"));

        SolicitudDominio sd = new SolicitudDominio(siguienteId(), TipoSolicitudDominio.REGISTRO,
                LocalDateTime.now().minusDays(8), c1.getIdentificacion(), c1);
        OpcionDominio op = new OpcionDominio("www.lauragomezdiseno.co", 1);
        op.setValida(true);
        sd.getOpciones().add(op);
        sd.setEstado(EstadoSolicitudDominio.REGISTRADA);
        sd.setObservacion("Registrado por el registrador externo.");
        sd.setContenidoXml(ServicioDominios.generarXml(sd));
        solicitudesDominio.add(sd);
    }
}
