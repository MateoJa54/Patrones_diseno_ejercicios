package com.game.products.horda;

import com.game.products.Personaje;
import com.game.products.PersonajeTipoA;

public class Orco extends Personaje implements PersonajeTipoA {
    public Orco() {
        this.foto = "orco.png";
        this.inteligencia = 3;
        this.fuerza = 9;
        this.poderMagico = 2;
        this.altura = 2.00;
        this.habilidades.add("Berserker");
    }
}
