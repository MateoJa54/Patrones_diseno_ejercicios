package com.mapwer.compression;

// Simulación didáctica. No implementa LZ real.
public class LempelZivCompression implements AlgoritmoCompresion {

    @Override
    public String comprimir(String texto) {
        // Simulamos LZ reemplazando repeticiones simples (muy básico) + etiqueta.
        String simplificado = texto.replace("AAAA", "A*4");
        return "LZ(" + simplificado + ")";
    }

    @Override
    public String nombre() {
        return "Lempel-Ziv";
    }
}
