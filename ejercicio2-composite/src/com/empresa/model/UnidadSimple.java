package com.empresa.model;

public class UnidadSimple implements UnidadNegocio {
    private final String gerente;
    private final int empleados;
    private final double beneficiosUltTrimestre;
    private final double inversionEdificios;
    private final double contratosPromedioSemana;

    public UnidadSimple(String gerente, int empleados, double beneficiosUltTrimestre,
                        double inversionEdificios, double contratosPromedioSemana) {
        this.gerente = gerente;
        this.empleados = empleados;
        this.beneficiosUltTrimestre = beneficiosUltTrimestre;
        this.inversionEdificios = inversionEdificios;
        this.contratosPromedioSemana = contratosPromedioSemana;
    }

    @Override
    public String getGerente() {
        return gerente;
    }

    @Override
    public int getNumeroEmpleados() {
        return empleados;
    }

    @Override
    public double getBeneficiosUltTrimestre() {
        return beneficiosUltTrimestre;
    }

    @Override
    public double getInversionEdificios() {
        return inversionEdificios;
    }

    @Override
    public double getContratosPromedioSemana() {
        return contratosPromedioSemana;
    }

    @Override
    public void imprimirResumen(String indent) {
        System.out.printf(
            "%s- UnidadSimple (Gerente=%s) | Emp=%d | Benef=%.2f | Inv=%.2f | ContrProm=%.2f%n",
            indent, gerente, empleados, beneficiosUltTrimestre, inversionEdificios, contratosPromedioSemana
        );
    }
}
