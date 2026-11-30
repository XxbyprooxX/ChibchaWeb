package edu.udistrital.ChibchaWeb.transicion;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Distribuidor;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Empleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Pagador;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Persona;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Direccion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Rol;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.SitioWeb;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.TarjetaCredito;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Copia de transición dominio → memoria de la GUI (ADR-003, plan de ACC-004 Q1 = a). Mientras CLI, EMP, DIST y demás
 * siguen simulados, la persona guardada en PostgreSQL también se registra en {@link AlmacenDatos} para que esas
 * pantallas y la sesión de la GUI la encuentren. No se copia el CVV (el dominio no lo tiene) ni la clave en claro.
 *
 * @trace CU-ACC-004
 */
final class EspejoPersonaGui {
    private static final BigDecimal CUPO_SIMULADO = new BigDecimal("3500000");

    private final AlmacenDatos almacen;

    EspejoPersonaGui(AlmacenDatos almacen) {
        this.almacen = almacen;
    }

    void copiar(Persona persona) {
        edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Persona copia = switch (persona) {
            case Cliente c -> cliente(c);
            case Empleado e -> empleado(e);
            case Distribuidor d -> distribuidor(d);
            default -> throw new IllegalArgumentException("Tipo de persona desconocido: " + persona.getClass());
        };
        copia.setTipoIdentificacion(almacen.tiposIdentificacion.stream()
                .filter(t -> t.getCodigo().equalsIgnoreCase(persona.tipoIdentificacion().codigo())).findFirst().orElseThrow());
        copia.setIdentificacion(persona.identificacion());
        copia.setNombreCompleto(persona.nombreCompleto());
        copia.setCorreo(persona.correo());
        copia.setTelefono(persona.telefono());
        persona.direccion().ifPresent(d -> copia.setDireccion(new Direccion(d.linea(), d.ciudad(), d.departamento(),
                d.pais(), d.codigoPostal())));
        if (persona instanceof Pagador pagador
                && copia instanceof edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Pagador destino) {
            pagador.tarjetas().forEach(t -> destino.getTarjetas().add(tarjeta(t)));
        }
        registrarCuenta(persona.cuenta(), copia);
    }

    private edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Cliente cliente(Cliente c) {
        var copia = new edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Cliente(almacen.siguienteId());
        c.sitiosWeb().stream().findFirst().ifPresent(s -> {
            copia.setPlan(almacen.planes.stream().filter(p -> p.getCodigo().equals(s.plan().codigo())).findFirst().orElseThrow());
            copia.setPeriodoPago(almacen.periodos.stream().filter(p -> p.getCodigo().equals(s.periodoPago().codigo()))
                    .findFirst().orElseThrow());
        });
        c.sitiosWeb().forEach(s -> copia.getSitiosWeb().add(new SitioWeb(almacen.siguienteId(), s.nombre(), s.nombre(),
                copia.getPlan(), copia.getPeriodoPago(), LocalDate.now())));
        almacen.clientes.add(copia);
        return copia;
    }

    private edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Empleado empleado(Empleado e) {
        var copia = new edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Empleado(almacen.siguienteId());
        copia.setCodigoEmpleado(e.codigoEmpleado());
        copia.setArea(almacen.area(e.area().codigo()));
        e.nivelSoporte().ifPresent(n -> copia.setNivelSoporte(almacen.nivel(n.numero())));
        almacen.empleados.add(copia);
        return copia;
    }

    private edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Distribuidor distribuidor(Distribuidor d) {
        var copia = new edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Distribuidor(almacen.siguienteId());
        copia.setCodigoDistribuidor(d.codigoDistribuidor());
        copia.setCategoria(almacen.categoria(d.categoria().codigo()));
        almacen.distribuidores.add(copia);
        return copia;
    }

    private TarjetaCredito tarjeta(edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito t) {
        TarjetaCredito copia = new TarjetaCredito(almacen.siguienteId(), t.numero(), t.nombreTitular(), t.mesVencimiento(),
                t.anioVencimiento(), "", almacen.franquicia(t.franquicia().codigo()), CUPO_SIMULADO);
        copia.setPredeterminada(t.esPredeterminada());
        return copia;
    }

    /** Como {@code AlmacenDatos.registrarUsuario}, pero con el hash ya calculado (la clave en claro no llega aquí). */
    private void registrarCuenta(Usuario cuenta, edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Persona persona) {
        Rol rol = Rol.valueOf(cuenta.rol().orElseThrow().codigo());
        var copia = new edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Usuario(almacen.siguienteId(),
                cuenta.nombreUsuario(), cuenta.hashCredencial(), rol);
        copia.setPersona(persona);
        copia.setCorreoVerificado(true);
        persona.setUsuario(copia);
        almacen.usuarios.add(copia);
    }
}
