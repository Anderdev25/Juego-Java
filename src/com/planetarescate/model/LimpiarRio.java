package com.planetarescate.model;

public class LimpiarRio implements AccionRestauracion {

    private String nombre;
    private int costo;
    private int impacto;

    public LimpiarRio() {
        this.nombre = "Limpiar Rio";
        this.costo = 25;
        this.impacto = 10;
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
        return "Limpieza de rio ejecutada: +" + impacto + "% salud, -" + costo + " creditos";
    }
}
