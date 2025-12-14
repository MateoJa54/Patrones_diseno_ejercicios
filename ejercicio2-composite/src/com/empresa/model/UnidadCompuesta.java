package com.empresa.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class UnidadCompuesta implements UnidadNegocio {
    private final String gerente;
    private final List<UnidadNegocio> unidades = new ArrayList<>();

    public UnidadCompuesta(String gerente) {
        this.gerente = gerente;
    }

    public void add(UnidadNegocio u) {
        if (u == null) throw new IllegalArgumentException("UnidadNegocio no puede ser null");
        unidades.add(u);
    }

    public void remove(UnidadNegocio u) {
        unidades.remove(u);
    }

    public List<UnidadNegocio> getUnidades() {
        return Collections.unmodifiableList(unidades);
    }

    @Override
    public String getGerente() {
        return gerente;
    }

    @Override
    public int getNumeroEmpleados() {
        int total = 0;
        for (UnidadNegocio u : unidades) {
            total += u.getNumeroEmpleados();
        }
        return total;
    }

    @Override
    public double getBeneficiosUltTrimestre() {
        double total = 0.0;
        for (UnidadNegocio u : unidades) {
            total += u.getBeneficiosUltTrimestre();
        }
        return total;
    }

    @Override
    public double getInversionEdificios() {
        double total = 0.0;
        for (UnidadNegocio u : unidades) {
            total += u.getInversionEdificios();
        }
        return total;
    }

    @Override
    public double getContratosPromedioSemana() {
        if (unidades.isEmpty()) return 0.0;
        double suma = 0.0;
        for (UnidadNegocio u : unidades) {
            suma += u.getContratosPromedioSemana();
        }
        return suma / unidades.size(); // promedio de promedios (según enunciado)
    }

    @Override
    public void imprimirResumen(String indent) {
        System.out.printf(
            "%s+ UnidadCompuesta (Gerente=%s) | Emp=%d | Benef=%.2f | Inv=%.2f | ContrProm=%.2f%n",
            indent, gerente, getNumeroEmpleados(), getBeneficiosUltTrimestre(),
            getInversionEdificios(), getContratosPromedioSemana()
        );

        for (UnidadNegocio u : unidades) {
            u.imprimirResumen(indent + "   ");
        }
    }
}
