// This is Factory Method

package com.planetarescate.patterns.creational;

import com.planetarescate.model.AccionRestauracion;
import com.planetarescate.model.Reforestar;
import com.planetarescate.model.LimpiarRio;
import com.planetarescate.model.InstalarSolar;

public class AccionFactory {

    public static AccionRestauracion crear(String tipo) {
        return switch (tipo.toUpperCase()) {
            case "REFORESTAR"   -> new Reforestar();
            case "LIMPIAR_RIO"  -> new LimpiarRio();
            case "SOLAR"        -> new InstalarSolar();
            default -> throw new IllegalArgumentException(
                    "Tipo de accion no reconocido: " + tipo
            );
        };
    }
}
