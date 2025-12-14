package com.empresa.domain;

import com.empresa.model.UnidadNegocio;

public class Empresa {
    private final String presidente;
    private final String ruc;
    private final String direccionPostal;
    private final UnidadNegocio raiz;

    public Empresa(String presidente, String ruc, String direccionPostal, UnidadNegocio raiz) {
        this.presidente = presidente;
        this.ruc = ruc;
        this.direccionPostal = direccionPostal;
        this.raiz = raiz;
    }

    public void imprimirReporte() {
        System.out.println("======================================");
        System.out.println("REPORTE EMPRESA");
        System.out.println("Presidente: " + presidente);
        System.out.println("RUC: " + ruc);
        System.out.println("Dirección: " + direccionPostal);
        System.out.println("--------------------------------------");
        System.out.println("Estructura y métricas agregadas:");
        raiz.imprimirResumen("");
        System.out.println("======================================");
    }
}
