package com.mapwer.component;

public class MensajeTextoClaro implements Mensaje {
    @Override
    public void enviar(String contenido) {
        System.out.println("[ENVIO - TEXTO CLARO] " + contenido);
    }
}
