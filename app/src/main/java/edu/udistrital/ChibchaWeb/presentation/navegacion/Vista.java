package edu.udistrital.ChibchaWeb.presentation.navegacion;

import edu.udistrital.ChibchaWeb.presentation.componentes.EncabezadoVista;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import java.awt.BorderLayout;

/**
 * Superclase de las pantallas de la aplicación. Provee encabezado (título, descripción, botón volver)
 * y un panel de contenido; cada subclase construye su interfaz en {@link #getContenido()}.
 */
public abstract class Vista extends JPanel {
    protected final Navegador nav;
    private final String titulo;
    private final String rutaPadre;
    private final EncabezadoVista encabezado;
    private final JPanel contenido = new JPanel(new BorderLayout());
    private String ruta;

    protected Vista(Navegador nav, String titulo, String descripcion, String rutaPadre) {
        super(new BorderLayout());
        this.nav = nav;
        this.titulo = titulo;
        this.rutaPadre = rutaPadre;
        setBackground(Tema.FONDO);
        setBorder(BorderFactory.createEmptyBorder(20, 28, 24, 28));
        encabezado = new EncabezadoVista(titulo, descripcion, rutaPadre == null ? null : e -> volver());
        add(encabezado, BorderLayout.NORTH);
        contenido.setOpaque(false);
        contenido.setBorder(BorderFactory.createEmptyBorder(16, 0, 0, 0));
        add(contenido, BorderLayout.CENTER);
    }

    protected JPanel getContenido() {
        return contenido;
    }

    protected EncabezadoVista getEncabezado() {
        return encabezado;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getRuta() {
        return ruta;
    }

    void setRuta(String ruta) {
        this.ruta = ruta;
    }

    /** Se invoca cada vez que la vista se vuelve visible; las subclases recargan datos aquí. */
    public void alMostrar() {
    }

    protected void volver() {
        if (rutaPadre != null) {
            nav.ir(rutaPadre);
        }
    }
}
