package com.mapwer.decorator;

import com.mapwer.component.Mensaje;
import com.mapwer.compression.AlgoritmoCompresion;

public class CompresionDecorator extends MensajeDecorator {
    private final AlgoritmoCompresion algoritmo;

    public CompresionDecorator(Mensaje wrappee, AlgoritmoCompresion algoritmo) {
        super(wrappee);
        if (algoritmo == null) throw new IllegalArgumentException("algoritmo no puede ser null");
        this.algoritmo = algoritmo;
    }

    @Override
    public void enviar(String contenido) {
        String comprimido = algoritmo.comprimir(contenido);
        System.out.println("[DECORATOR - COMPRESION] Algoritmo=" + algoritmo.nombre());
        super.enviar(comprimido);
    }
}
