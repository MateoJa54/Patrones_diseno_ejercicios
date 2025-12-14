package com.game.products.horda;

import com.game.products.Personaje;
import com.game.products.PersonajeTipoB;

public class NoMuerto extends Personaje implements PersonajeTipoB {
    public NoMuerto() {
        this.foto = "nomuerto.png";
        this.inteligencia = 6;
        this.fuerza = 5;
        this.poderMagico = 7;
        this.altura = 1.80;
        this.habilidades.add("Maldición");
    }
}
