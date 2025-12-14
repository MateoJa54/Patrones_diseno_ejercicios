package com.mapwer.decorator;

import com.mapwer.component.Mensaje;
import java.util.Base64;

public class CifradoDecorator extends MensajeDecorator {
    private final String clave;

    public CifradoDecorator(Mensaje wrappee, String clave) {
        super(wrappee);
        this.clave = (clave == null || clave.isBlank()) ? "DEFAULT_KEY" : clave;
    }

    @Override
    public void enviar(String contenido) {
        // Simulación: "cifrar" = Base64 + etiqueta con clave (NO es cifrado real)
        String base64 = Base64.getEncoder().encodeToString(contenido.getBytes());
        String cifrado = "ENC[" + clave + "]:" + base64;

        System.out.println("[DECORATOR - CIFRADO] clave=" + clave);
        super.enviar(cifrado);
    }
}
