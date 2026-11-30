package edu.udistrital.ChibchaWeb.presentation.componentes;

import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/** Adaptador que ejecuta una acción ante cualquier cambio del documento. */
public class OyenteDocumento implements DocumentListener {
    private final Runnable accion;

    public OyenteDocumento(Runnable accion) {
        this.accion = accion;
    }

    @Override
    public void insertUpdate(DocumentEvent e) {
        accion.run();
    }

    @Override
    public void removeUpdate(DocumentEvent e) {
        accion.run();
    }

    @Override
    public void changedUpdate(DocumentEvent e) {
        accion.run();
    }
}
