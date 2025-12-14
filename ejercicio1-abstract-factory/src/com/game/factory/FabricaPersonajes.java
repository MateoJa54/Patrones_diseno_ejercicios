package com.game.factory;

import com.game.products.PersonajeTipoA;
import com.game.products.PersonajeTipoB;

public interface FabricaPersonajes {
    PersonajeTipoA createProductA();
    PersonajeTipoB createProductB();
}
