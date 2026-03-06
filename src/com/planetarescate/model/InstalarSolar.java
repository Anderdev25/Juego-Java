package com.planetarescate.model;

public class InstalarSolar implements AccionRestauracion {

    private String nombre;
    private int costo;
    private int impacto;

    public InstalarSolar() {
        this.nombre = "Instalar Solar";
        this.costo = 30;
        this.impacto = 12;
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
        return "Paneles solares instalados: +" + impacto + "% salud, -" + costo + " creditos";
    }
}
