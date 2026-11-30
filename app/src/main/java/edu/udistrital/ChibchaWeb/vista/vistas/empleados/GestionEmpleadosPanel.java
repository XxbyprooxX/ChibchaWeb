package edu.udistrital.ChibchaWeb.vista.vistas.empleados;

import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.AreaEmpleado;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.vista.componentes.Componentes;
import edu.udistrital.ChibchaWeb.vista.componentes.MenuOpciones;
import edu.udistrital.ChibchaWeb.vista.componentes.TarjetaMetrica;
import edu.udistrital.ChibchaWeb.vista.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.vista.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.vista.navegacion.Vista;
import edu.udistrital.ChibchaWeb.vista.tema.Tema;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;

/** EMP-001 Gestionar Empleado: opciones Crear, Modificar y Eliminar Perfil Empleado. */
public class GestionEmpleadosPanel extends Vista {
    private final JPanel metricas = new JPanel(new GridLayout(1, 3, 16, 0));

    public GestionEmpleadosPanel(Navegador nav) {
        super(nav, "Gestión de Empleados", "EMP-001 · Administre los perfiles del personal de ChibchaWeb.", Rutas.INICIO);
        JPanel cuerpo = new JPanel(new BorderLayout(0, 22));
        cuerpo.setOpaque(false);
        metricas.setOpaque(false);
        cuerpo.add(metricas, BorderLayout.NORTH);
        MenuOpciones menu = new MenuOpciones(3)
                .agregar("CE", "Crear Perfil Empleado", "Registrar un nuevo empleado con su rol y contraseña temporal.",
                        "EMP-002", () -> nav.ir(Rutas.EMP_CREAR))
                .agregar("ME", "Modificar Perfil Empleado", "Actualizar los datos o el rol de un empleado existente.",
                        "EMP-003", () -> nav.ir(Rutas.EMP_MODIFICAR))
                .agregar("EE", "Eliminar Perfil Empleado", "Retirar el perfil y las credenciales de un empleado.",
                        "EMP-004", () -> nav.ir(Rutas.EMP_ELIMINAR));
        cuerpo.add(menu, BorderLayout.CENTER);
        getContenido().add(Componentes.desplazable(cuerpo), BorderLayout.CENTER);
    }

    @Override
    public void alMostrar() {
        metricas.removeAll();
        Color[] colores = {Tema.PRIMARIO, Tema.ACENTO, Tema.EXITO};
        int i = 0;
        for (AreaEmpleado a : nav.servicios().catalogos().areas()) {
            long n = nav.servicios().resumen().empleados().stream().filter(e -> e.getArea() == a).count();
            metricas.add(new TarjetaMetrica(a.getNombre(), String.valueOf(n), "empleado(s) · rol "
                    + a.getRolAsociado().getEtiqueta(), colores[i++ % colores.length]));
        }
        metricas.revalidate();
        metricas.repaint();
    }
}
