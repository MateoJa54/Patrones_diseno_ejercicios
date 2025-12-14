package com.empresa;

import com.empresa.domain.Empresa;
import com.empresa.model.UnidadCompuesta;
import com.empresa.model.UnidadSimple;

public class Main {
    public static void main(String[] args) {

        // Leaves (unidades sin subunidades)
        UnidadSimple ventasQuito = new UnidadSimple("Gerente Ventas Quito", 12, 45000, 15000, 18);
        UnidadSimple ventasGuayaquil = new UnidadSimple("Gerente Ventas GYE", 9, 38000, 12000, 14);

        UnidadSimple devBackend = new UnidadSimple("Gerente Backend", 8, 62000, 25000, 10);
        UnidadSimple devFrontend = new UnidadSimple("Gerente Frontend", 6, 41000, 18000, 12);

        UnidadSimple finanzas = new UnidadSimple("Gerente Finanzas", 5, 30000, 8000, 6);

        // Composites (unidades con subunidades)
        UnidadCompuesta unidadVentas = new UnidadCompuesta("Gerente Regional Ventas");
        unidadVentas.add(ventasQuito);
        unidadVentas.add(ventasGuayaquil);

        UnidadCompuesta unidadTI = new UnidadCompuesta("Gerente TI");
        unidadTI.add(devBackend);
        unidadTI.add(devFrontend);

        // Unidad raíz de la empresa (compuesta)
        UnidadCompuesta corporativo = new UnidadCompuesta("Gerente Corporativo");
        corporativo.add(unidadVentas);
        corporativo.add(unidadTI);
        corporativo.add(finanzas);

        // Empresa con datos generales
        Empresa empresa = new Empresa(
                "María Fernanda Pérez",
                "1799999999001",
                "Av. Principal 123, Quito - Ecuador",
                corporativo
        );

        // Reporte
        empresa.imprimirReporte();
    }
}
