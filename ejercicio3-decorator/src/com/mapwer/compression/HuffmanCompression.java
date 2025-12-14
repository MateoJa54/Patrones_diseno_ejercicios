package com.mapwer.compression;

// Simulación didáctica. No implementa Huffman real.
// En producción, aquí iría el algoritmo real.
public class HuffmanCompression implements AlgoritmoCompresion {

    @Override
    public String comprimir(String texto) {
        // Simulamos "comprimir" reduciendo espacios repetidos y envolviendo etiqueta.
        String compactado = texto.replaceAll("\\s+", " ").trim();
        return "HUF(" + compactado + ")";
    }

    @Override
    public String nombre() {
        return "Huffman";
    }
}
