package com.game.products.alianza;

import com.game.products.Personaje;
import com.game.products.PersonajeTipoB;

public class Elfo extends Personaje implements PersonajeTipoB {
    public Elfo() {
        this.foto = "elfo.png";
        this.inteligencia = 8;
        this.fuerza = 4;
        this.poderMagico = 8;
        this.altura = 1.85;
        this.habilidades.add("Arquería");
    }
}
