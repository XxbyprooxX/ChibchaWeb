package edu.udistrital.ChibchaWeb.presentation.principal;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Modulo;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Sesion;
import edu.udistrital.ChibchaWeb.presentation.componentes.Avatar;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.EnumMap;
import java.util.Map;

/** Menú lateral con los módulos habilitados para el rol del usuario (RF-31). */
public class BarraLateral extends JPanel {
    private final Map<Modulo, ElementoMenu> elementos = new EnumMap<>(Modulo.class);

    public BarraLateral(Navegador nav, Runnable alCerrarSesion) {
        super(new BorderLayout());
        setBackground(Tema.LATERAL);
        setPreferredSize(new Dimension(252, 10));
        setBorder(BorderFactory.createEmptyBorder(22, 14, 18, 14));

        JPanel arriba = new JPanel();
        arriba.setOpaque(false);
        arriba.setLayout(new BoxLayout(arriba, BoxLayout.Y_AXIS));
        JPanel logo = new JPanel(new BorderLayout(10, 0));
        logo.setOpaque(false);
        logo.add(new Avatar("CW", 36, Tema.ACENTO, Tema.LATERAL, false), BorderLayout.WEST);
        JLabel nombre = new JLabel("<html><b>ChibchaWeb</b><br><span style='font-size:9px'>Gestión de hosting</span></html>");
        nombre.setForeground(Color.WHITE);
        nombre.setFont(Tema.fuente(Font.PLAIN, 14));
        logo.add(nombre, BorderLayout.CENTER);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        logo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        arriba.add(logo);
        arriba.add(Box.createVerticalStrut(28));
        JLabel seccion = new JLabel("MÓDULOS");
        seccion.setFont(Tema.fuente(Font.BOLD, 10));
        seccion.setForeground(new Color(0x6F7D95));
        seccion.setBorder(BorderFactory.createEmptyBorder(0, 10, 8, 0));
        seccion.setAlignmentX(Component.LEFT_ALIGNMENT);
        arriba.add(seccion);
        for (Modulo m : Modulo.values()) {
            if (m.permite(Sesion.rol())) {
                ElementoMenu e = new ElementoMenu(m, () -> nav.ir(Rutas.rutaDe(m)));
                elementos.put(m, e);
                arriba.add(e);
                arriba.add(Box.createVerticalStrut(2));
            }
        }
        add(arriba, BorderLayout.NORTH);

        JPanel abajo = new JPanel(new BorderLayout(0, 10));
        abajo.setOpaque(false);
        JPanel usuario = new JPanel(new BorderLayout(10, 0));
        usuario.setOpaque(false);
        usuario.add(new Avatar(Avatar.iniciales(Sesion.persona().getNombreCompleto()), 34,
                Tema.LATERAL_HOVER, Tema.ACENTO, true), BorderLayout.WEST);
        JLabel datos = new JLabel("<html><b>" + Sesion.usuario().getNombreUsuario() + "</b><br>"
                + "<span style='color:#8FA0BA'>" + Sesion.rol().getEtiqueta() + "</span></html>");
        datos.setForeground(Color.WHITE);
        datos.setFont(Tema.pequena());
        usuario.add(datos, BorderLayout.CENTER);
        abajo.add(usuario, BorderLayout.NORTH);
        JButton salir = new JButton("Cerrar sesión");
        salir.setFont(Tema.negrita());
        salir.setForeground(new Color(0xF5B7B1));
        salir.setContentAreaFilled(false);
        salir.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0x2C3E5C)), BorderFactory.createEmptyBorder(9, 10, 9, 10)));
        salir.setFocusPainted(false);
        salir.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        salir.addActionListener(e -> alCerrarSesion.run());
        abajo.add(salir, BorderLayout.SOUTH);
        add(abajo, BorderLayout.SOUTH);

        nav.alCambiar(v -> marcar(Rutas.moduloDe(v.getRuta())));
    }

    private void marcar(Modulo activo) {
        elementos.forEach((m, e) -> e.setActivo(m == activo));
    }

    private static final class ElementoMenu extends JPanel {
        private boolean activo;
        private boolean hover;

        ElementoMenu(Modulo m, Runnable accion) {
            super(new BorderLayout(10, 0));
            setOpaque(false);
            setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
            setAlignmentX(Component.LEFT_ALIGNMENT);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setToolTipText(m.getDescripcion());
            Avatar a = new Avatar(m.getSigla(), 26, new Color(255, 255, 255, 22), Tema.LATERAL_TEXTO, false);
            add(a, BorderLayout.WEST);
            JLabel t = new JLabel(m.getTitulo());
            t.setFont(Tema.fuente(Font.PLAIN, 13));
            t.setForeground(Tema.LATERAL_TEXTO);
            add(t, BorderLayout.CENTER);
            addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseEntered(java.awt.event.MouseEvent e) {
                    hover = true;
                    repaint();
                }

                @Override
                public void mouseExited(java.awt.event.MouseEvent e) {
                    hover = false;
                    repaint();
                }

                @Override
                public void mouseClicked(java.awt.event.MouseEvent e) {
                    accion.run();
                }
            });
        }

        void setActivo(boolean activo) {
            this.activo = activo;
            for (Component c : getComponents()) {
                if (c instanceof JLabel l) {
                    l.setForeground(activo ? Color.WHITE : Tema.LATERAL_TEXTO);
                    l.setFont(Tema.fuente(activo ? Font.BOLD : Font.PLAIN, 13));
                }
            }
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            if (activo || hover) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(activo ? new Color(0x23395E) : Tema.LATERAL_HOVER);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                if (activo) {
                    g2.setColor(Tema.ACENTO);
                    g2.fillRoundRect(0, 8, 4, getHeight() - 16, 4, 4);
                }
                g2.dispose();
            }
            super.paintComponent(g);
        }
    }
}
