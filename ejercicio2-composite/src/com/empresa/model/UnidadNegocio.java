package com.empresa.model;

public interface UnidadNegocio {
    String getGerente();
    int getNumeroEmpleados();
    double getBeneficiosUltTrimestre();
    double getInversionEdificios();
    double getContratosPromedioSemana();

    // útil para ver jerarquía en consola
    void imprimirResumen(String indent);
}
