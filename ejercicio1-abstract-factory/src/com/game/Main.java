package com.game;

import com.game.client.Cliente;
import com.game.client.RepositorioPersonajes;
import com.game.factory.FabricaAlianza;
import com.game.factory.FabricaHorda;
import com.game.factory.FabricaPersonajes;
import com.game.products.Personaje;

public class Main {
    public static void main(String[] args) {
        RepositorioPersonajes repo = new RepositorioPersonajes();

        // 1) Crear personajes de la ALIANZA
        FabricaPersonajes alianzaFactory = new FabricaAlianza();
        Cliente clienteAlianza = new Cliente(alianzaFactory, repo);

        clienteAlianza.crearYGuardarTipoA("ArthasLite", 5, 2);   // Humano con bajo poder mágico
        clienteAlianza.crearYGuardarTipoB("Sylvanae", 9, 10);   // Elfo con alto poder mágico

        // 2) Crear personajes de la HORDA
        FabricaPersonajes hordaFactory = new FabricaHorda();
        Cliente clienteHorda = new Cliente(hordaFactory, repo);

        clienteHorda.crearYGuardarTipoA("Grommash", 10, 1);     // Orco con mucha fuerza
        clienteHorda.crearYGuardarTipoB("Morbidius", 6, 8);     // No muerto con magia alta

        // 3) Seleccionar un personaje para jugar
        Personaje seleccionado = clienteHorda.seleccionarPersonaje("Grommash");

        if (seleccionado != null) {
            System.out.println("\nPersonaje seleccionado para jugar:");
            seleccionado.mostrarFicha();
        } else {
            System.out.println("No se encontró el personaje.");
        }
    }
}
