package edu.udistrital.ChibchaWeb.presentation.principal;

import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Formatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Sesion;
import edu.udistrital.ChibchaWeb.presentation.componentes.Insignia;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.time.LocalDate;

/** Barra superior con ruta de navegación (migas), fecha y rol del usuario. */
public class BarraSuperior extends JPanel {
    private final JLabel migas = new JLabel();

    public BarraSuperior(Navegador nav) {
        super(new BorderLayout());
        setBackground(Tema.SUPERFICIE);
        setBorder(BorderFactory.createCompoundBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Tema.BORDE),
                BorderFactory.createEmptyBorder(12, 28, 12, 24)));
        migas.setFont(Tema.normal());
        migas.setForeground(Tema.TEXTO_SECUNDARIO);
        add(migas, BorderLayout.WEST);

        JPanel derecha = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        derecha.setOpaque(false);
        JLabel fecha = new JLabel(Formatos.fecha(LocalDate.now()));
        fecha.setFont(Tema.pequena());
        fecha.setForeground(Tema.TEXTO_SUAVE);
        derecha.add(fecha);
        derecha.add(new Insignia(Sesion.rol().getEtiqueta(), Insignia.Tono.INFO));
        JLabel nombre = new JLabel(Sesion.persona().getNombreCompleto());
        nombre.setFont(Tema.negrita());
        nombre.setForeground(Tema.TEXTO);
        derecha.add(nombre);
        add(derecha, BorderLayout.EAST);

        nav.alCambiar(v -> {
            String modulo = Rutas.moduloDe(v.getRuta()).getTitulo();
            migas.setText(modulo.equals(v.getTitulo()) ? "<html><b style='color:#1C2533'>" + modulo + "</b></html>"
                    : "<html>" + modulo + "  <span style='color:#98A2B3'>/</span>  <b style='color:#1C2533'>"
                    + v.getTitulo() + "</b></html>");
        });
    }
}
