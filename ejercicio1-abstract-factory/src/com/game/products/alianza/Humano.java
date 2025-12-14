package com.game.products.alianza;

import com.game.products.Personaje;
import com.game.products.PersonajeTipoA;

public class Humano extends Personaje implements PersonajeTipoA {
    public Humano() {
        // valores base (prototipo conceptual)
        this.foto = "humano.png";
        this.inteligencia = 6;
        this.fuerza = 6;
        this.poderMagico = 3;
        this.altura = 1.75;
        this.habilidades.add("Diplomacia");
    }
}
