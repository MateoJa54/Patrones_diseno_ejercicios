package com.game.factory;

import com.game.products.PersonajeTipoA;
import com.game.products.PersonajeTipoB;
import com.game.products.horda.Orco;
import com.game.products.horda.NoMuerto;

public class FabricaHorda implements FabricaPersonajes {
    @Override
    public PersonajeTipoA createProductA() {
        return new Orco();
    }

    @Override
    public PersonajeTipoB createProductB() {
        return new NoMuerto();
    }
}
