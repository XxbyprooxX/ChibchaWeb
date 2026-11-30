package edu.udistrital.ChibchaWeb.presentation.vistas.distribuidores;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.ChequeComision;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Formatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.NumeroEnLetras;
import edu.udistrital.ChibchaWeb.presentation.componentes.Boton;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Window;
import java.awt.datatransfer.StringSelection;

/** Documento del cheque de pago de comisión generado en DIST-005 (RF-22).
 * <p>Fuera de alcance (contrato_casos_de_uso.pdf, cláusula segunda: DIST-005). Se conserva sin cambios con su servicio simulado (ADR-003).
 */
public class ChequeDialog extends JDialog {
    public ChequeDialog(Component padre, ChequeComision cheque) {
        super(Componentes.ventanaDe(padre), "Cheque de comisión " + cheque.getNumero(),
                ModalityType.APPLICATION_MODAL);
        JPanel raiz = new JPanel(new BorderLayout(0, 16));
        raiz.setBackground(Tema.SUPERFICIE);
        raiz.setBorder(BorderFactory.createEmptyBorder(22, 24, 18, 24));
        raiz.add(Componentes.cabeceraSeccion("Documento de cheque generado",
                "El distribuidor fue notificado del pago por correo electrónico.", null), BorderLayout.NORTH);
        raiz.add(new LienzoCheque(cheque), BorderLayout.CENTER);
        String texto = "Cheque " + cheque.getNumero() + " · " + cheque.getBeneficiario().getNombreCompleto() + " · "
                + Formatos.moneda(cheque.getValor());
        raiz.add(Componentes.filaBotones(FlowLayout.RIGHT,
                new Boton("Copiar resumen", Boton.Variante.SECUNDARIO, e -> java.awt.Toolkit.getDefaultToolkit()
                        .getSystemClipboard().setContents(new StringSelection(texto), null)),
                new Boton("Aceptar", Boton.Variante.PRIMARIO, e -> dispose())), BorderLayout.SOUTH);
        setContentPane(raiz);
        setResizable(false);
        pack();
        Window w = getOwner();
        setLocationRelativeTo(w);
    }

    private static final class LienzoCheque extends JComponent {
        private final ChequeComision ch;

        LienzoCheque(ChequeComision ch) {
            this.ch = ch;
            setPreferredSize(new Dimension(680, 290));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            int w = getWidth() - 2;
            int h = getHeight() - 2;
            g2.setPaint(new GradientPaint(0, 0, new Color(0xFBF6EA), w, h, new Color(0xF1E6CC)));
            g2.fillRoundRect(0, 0, w, h, 18, 18);
            g2.setColor(new Color(0xD8C59A));
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawRoundRect(0, 0, w, h, 18, 18);
            g2.setColor(new Color(212, 149, 43, 28));
            for (int i = 0; i < w; i += 14) {
                g2.drawLine(i, 0, i + 60, h);
            }
            g2.setColor(Tema.LATERAL);
            g2.setFont(Tema.fuente(Font.BOLD, 20));
            g2.drawString("ChibchaWeb S.A.S.", 26, 40);
            g2.setFont(Tema.fuente(Font.PLAIN, 11));
            g2.setColor(Tema.TEXTO_SECUNDARIO);
            g2.drawString("NIT 901.000.123-4 · Pago de comisiones a distribuidores", 26, 58);
            g2.setFont(Tema.fuente(Font.BOLD, 13));
            g2.setColor(Tema.TEXTO);
            g2.drawString("No. " + ch.getNumero(), w - 170, 38);
            g2.setFont(Tema.fuente(Font.PLAIN, 12));
            g2.drawString("Fecha: " + Formatos.fecha(ch.getFechaEmision()), w - 170, 58);

            g2.setFont(Tema.fuente(Font.PLAIN, 12));
            g2.setColor(Tema.TEXTO_SECUNDARIO);
            g2.drawString("Páguese a la orden de", 26, 100);
            g2.setFont(Tema.fuente(Font.BOLD, 16));
            g2.setColor(Tema.TEXTO);
            g2.drawString(ch.getBeneficiario().getNombreCompleto() + "  (NIT " + ch.getBeneficiario().getIdentificacion() + ")", 26, 124);
            g2.setColor(new Color(0xB8A577));
            g2.drawLine(26, 132, w - 200, 132);

            g2.setColor(Tema.SUPERFICIE);
            g2.fillRoundRect(w - 186, 98, 160, 40, 10, 10);
            g2.setColor(new Color(0xB8A577));
            g2.drawRoundRect(w - 186, 98, 160, 40, 10, 10);
            g2.setColor(Tema.PRIMARIO);
            g2.setFont(Tema.fuente(Font.BOLD, 17));
            g2.drawString(Formatos.moneda(ch.getValor()), w - 176, 125);

            g2.setFont(Tema.fuente(Font.PLAIN, 12));
            g2.setColor(Tema.TEXTO_SECUNDARIO);
            g2.drawString("La suma de", 26, 164);
            g2.setFont(Tema.fuente(Font.ITALIC, 13));
            g2.setColor(Tema.TEXTO);
            String letras = NumeroEnLetras.convertir(ch.getValor().longValue()) + " pesos m/cte.";
            g2.drawString(Character.toUpperCase(letras.charAt(0)) + letras.substring(1), 26, 184);
            g2.setColor(new Color(0xB8A577));
            g2.drawLine(26, 192, w - 26, 192);

            g2.setFont(Tema.fuente(Font.PLAIN, 11));
            g2.setColor(Tema.TEXTO_SECUNDARIO);
            g2.drawString("Categoría " + ch.getCategoriaAplicada().getNombre() + " · " + Formatos.porcentaje(ch.getPorcentajeAplicado())
                    + " sobre " + Formatos.moneda(ch.getTotalVentasBase()) + " en " + ch.getCantidadVentasActivas()
                    + " ventas activas", 26, 222);
            g2.setColor(Tema.TEXTO);
            g2.drawLine(w - 230, 250, w - 30, 250);
            g2.setFont(Tema.fuente(Font.PLAIN, 11));
            g2.drawString("Firma autorizada · Tesorería", w - 210, 266);
            g2.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
            g2.drawString("|" + ch.getNumero().replace("CHQ-", "") + "|  0012345678:  " + ch.getBeneficiario().getCodigoDistribuidor(), 26, 266);
            g2.dispose();
        }
    }
}
