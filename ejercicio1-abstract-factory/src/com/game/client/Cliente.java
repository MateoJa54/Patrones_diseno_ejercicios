package com.game.client;

import com.game.factory.FabricaPersonajes;
import com.game.products.Personaje;
import com.game.products.PersonajeTipoA;
import com.game.products.PersonajeTipoB;

public class Cliente {
    private final FabricaPersonajes factory;
    private final RepositorioPersonajes repo;

    public Cliente(FabricaPersonajes factory, RepositorioPersonajes repo) {
        this.factory = factory;
        this.repo = repo;
    }

    public Personaje crearYGuardarTipoA(String nombre, int fuerza, int poderMagico) {
        PersonajeTipoA a = factory.createProductA();
        Personaje p = (Personaje) a; // seguro porque nuestros concretos extienden Personaje
        p.setNombre(nombre);
        p.setFuerza(fuerza);
        p.setPoderMagico(poderMagico);
        repo.agregar(p);
        return p;
    }

    public Personaje crearYGuardarTipoB(String nombre, int inteligencia, int poderMagico) {
        PersonajeTipoB b = factory.createProductB();
        Personaje p = (Personaje) b;
        p.setNombre(nombre);
        p.setInteligencia(inteligencia);
        p.setPoderMagico(poderMagico);
        repo.agregar(p);
        return p;
    }

    public Personaje seleccionarPersonaje(String nombre) {
        return repo.seleccionarPorNombre(nombre);
    }
}
