package com.mapwer.decorator;

import com.mapwer.component.Mensaje;

public abstract class MensajeDecorator implements Mensaje {
    protected final Mensaje wrappee;

    protected MensajeDecorator(Mensaje wrappee) {
        if (wrappee == null) throw new IllegalArgumentException("wrappee no puede ser null");
        this.wrappee = wrappee;
    }

    @Override
    public void enviar(String contenido) {
        wrappee.enviar(contenido);
    }
}
