package com.planetarescate.model;

public class Reforestar implements AccionRestauracion {

    private String nombre;
    private int costo;
    private int impacto;

    public Reforestar() {
        this.nombre = "Reforestar";
        this.costo = 20;
        this.impacto = 8;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public int getCostoCreditos() {
        return costo;
    }

    @Override
    public int getImpactoSalud() {
        return impacto;
    }

    @Override
    public String ejecutar() {
        return "Reforestacion ejecutada: +" + impacto + "% salud, -" + costo + " creditos";
    }
}
