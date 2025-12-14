package com.mapwer.decorator;

import com.mapwer.component.Mensaje;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class FirmaDecorator extends MensajeDecorator {
    private final String clavePrivadaSimulada;

    public FirmaDecorator(Mensaje wrappee, String clavePrivadaSimulada) {
        super(wrappee);
        this.clavePrivadaSimulada = (clavePrivadaSimulada == null || clavePrivadaSimulada.isBlank())
                ? "PRIVATE_KEY_SIM"
                : clavePrivadaSimulada;
    }

    @Override
    public void enviar(String contenido) {
        // Simulación: firma = hash SHA-256 de (contenido + clavePrivadaSimulada)
        String firma = sha256Hex(contenido + "::" + clavePrivadaSimulada);
        String firmado = contenido + " | SIG=" + firma;

        System.out.println("[DECORATOR - FIRMA] firmando con clavePrivadaSimulada");
        super.enviar(firmado);
    }

    private String sha256Hex(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException("Error generando firma", e);
        }
    }
}
