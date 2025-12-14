package com.game.factory;

import com.game.products.PersonajeTipoA;
import com.game.products.PersonajeTipoB;
import com.game.products.alianza.Humano;
import com.game.products.alianza.Elfo;

public class FabricaAlianza implements FabricaPersonajes {
    @Override
    public PersonajeTipoA createProductA() {
        return new Humano();
    }

    @Override
    public PersonajeTipoB createProductB() {
        return new Elfo();
    }
}
