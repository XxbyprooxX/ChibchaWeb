package edu.udistrital.ChibchaWeb.controlador.simulado.servicio;

import edu.udistrital.ChibchaWeb.controlador.puertos.*;

import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.*;

import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * CONS-002/003/004 con el control de acceso del ProxyAutorizacionConsultas:
 * cada rol solo ve lo que le corresponde (los clientes, distribuidores y empleados ven su propia información).
 */
public class ServicioConsultas implements PuertoConsultas {
    public enum Criterio {
        TODOS("Todos"), IDENTIFICACION("Cédula / NIT"), USUARIO("Usuario / Nickname"),
        CORREO("Correo"), TELEFONO("Teléfono"), NOMBRE("Nombre");

        private final String etiqueta;

        Criterio(String etiqueta) {
            this.etiqueta = etiqueta;
        }

        @Override
        public String toString() {
            return etiqueta;
        }
    }

    private final AlmacenDatos almacen = AlmacenDatos.get();

    public boolean puedeConsultarTodosLosClientes() {
        return Sesion.rol() != Rol.CLIENTE;
    }

    public boolean puedeConsultarDistribuidores() {
        return Sesion.rol() == Rol.ADMINISTRADOR || Sesion.rol().esEmpleado() || Sesion.rol() == Rol.DISTRIBUIDOR;
    }

    public boolean puedeConsultarEmpleados() {
        return Sesion.rol() == Rol.ADMINISTRADOR || Sesion.rol().esEmpleado();
    }

    public boolean soloPropio(Class<? extends Persona> tipo) {
        Rol r = Sesion.rol();
        if (tipo == Cliente.class) return r == Rol.CLIENTE;
        if (tipo == Distribuidor.class) return r == Rol.DISTRIBUIDOR;
        if (tipo == Empleado.class) return r == Rol.EMPLEADO || r == Rol.SOPORTE;
        return false;
    }

    private <T extends Persona> List<T> filtrar(Stream<T> origen, Class<T> tipo, Criterio criterio, String valor) {
        String v = valor == null ? "" : valor.trim().toLowerCase(Locale.ROOT);
        Function<T, String> campo = switch (criterio) {
            case IDENTIFICACION -> Persona::getIdentificacion;
            case USUARIO -> Persona::getNombreUsuario;
            case CORREO -> Persona::getCorreo;
            case TELEFONO -> Persona::getTelefono;
            case NOMBRE -> Persona::getNombreCompleto;
            case TODOS -> p -> String.join(" ", p.getIdentificacion(), p.getNombreUsuario(), p.getCorreo(),
                    p.getTelefono(), p.getNombreCompleto());
        };
        Stream<T> s = origen;
        if (soloPropio(tipo)) {
            s = s.filter(p -> p == Sesion.persona());
        }
        return s.filter(p -> v.isEmpty() || campo.apply(p).toLowerCase(Locale.ROOT).contains(v))
                .collect(Collectors.toList());
    }

    /** La GUI presentada abría el detalle de lo que ya listaba: solo se exige el alcance propio. */
    public void verDetalle(Persona persona) throws ExcepcionBaseDatos, ExcepcionNegocio {
        almacen.verificarConexion();
        if (soloPropio(persona.getClass()) && persona != Sesion.persona()) {
            throw new ExcepcionNegocio("Solo puede consultar sus propios datos.");
        }
    }

    public List<Cliente> consultarClientes(Criterio c, String valor) throws ExcepcionBaseDatos {
        almacen.verificarConexion();
        return filtrar(almacen.clientes.stream(), Cliente.class, c, valor);
    }

    public List<Distribuidor> consultarDistribuidores(Criterio c, String valor) throws ExcepcionBaseDatos {
        almacen.verificarConexion();
        return filtrar(almacen.distribuidores.stream(), Distribuidor.class, c, valor);
    }

    public List<Empleado> consultarEmpleados(Criterio c, String valor) throws ExcepcionBaseDatos {
        almacen.verificarConexion();
        return filtrar(almacen.empleados.stream(), Empleado.class, c, valor);
    }
}
