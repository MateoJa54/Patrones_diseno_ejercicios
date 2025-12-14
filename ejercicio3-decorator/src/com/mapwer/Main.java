package com.mapwer;

import com.mapwer.component.Mensaje;
import com.mapwer.component.MensajeTextoClaro;
import com.mapwer.compression.HuffmanCompression;
import com.mapwer.compression.LempelZivCompression;
import com.mapwer.decorator.CifradoDecorator;
import com.mapwer.decorator.CompresionDecorator;
import com.mapwer.decorator.FirmaDecorator;

public class Main {
    public static void main(String[] args) {

        String contenido = "ALERTA MERCADO: AAAAA sube fuerte. Recomendación: comprar y mantener.";

        // 1) Por defecto (texto claro)
        Mensaje m1 = new MensajeTextoClaro();
        m1.enviar(contenido);

        System.out.println("\n---\n");

        // 2) Comprimido (Huffman) y enviado
        Mensaje m2 = new CompresionDecorator(
                new MensajeTextoClaro(),
                new HuffmanCompression()
        );
        m2.enviar(contenido);

        System.out.println("\n---\n");

        // 3) Comprimido (LZ) + Cifrado
        Mensaje m3 = new CifradoDecorator(
                new CompresionDecorator(
                        new MensajeTextoClaro(),
                        new LempelZivCompression()
                ),
                "CLAVE_123"
        );
        m3.enviar(contenido);

        System.out.println("\n---\n");

        // 4) Comprimido (Huffman) + Cifrado + Firma (cadena completa)
        Mensaje m4 = new FirmaDecorator(
                new CifradoDecorator(
                        new CompresionDecorator(
                                new MensajeTextoClaro(),
                                new HuffmanCompression()
                        ),
                        "CLAVE_SUPER"
                ),
                "PRIVATE_KEY_ANALISTA"
        );
        m4.enviar(contenido);
    }
}
