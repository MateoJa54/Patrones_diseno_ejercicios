package com.game.client;

import java.util.ArrayList;
import java.util.List;

import com.game.products.Personaje;

public class RepositorioPersonajes {
    private final List<Personaje> personajes = new ArrayList<>();

    public void agregar(Personaje p) {
        personajes.add(p);
    }

    public List<Personaje> listar() {
        return new ArrayList<>(personajes);
    }

    public Personaje seleccionarPorNombre(String nombre) {
        return personajes.stream()
                .filter(p -> p.getNombre() != null && p.getNombre().equalsIgnoreCase(nombre))
                .findFirst()
                .orElse(null);
    }
}
