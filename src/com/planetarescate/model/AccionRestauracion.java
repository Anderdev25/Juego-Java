package com.planetarescate.model;

public interface AccionRestauracion {
    String getNombre();
    int getCostoCreditos();
    int getImpactoSalud();
    String ejecutar();
}
