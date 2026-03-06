// This is Builder

package com.planetarescate.model;

public class AccionDetalle {

    private String nombre;
    private String descripcion;
    private int costo;
    private int impacto;
    private int turno;

    private AccionDetalle() {}

    public String getNombre()      { return nombre; }
    public String getDescripcion() { return descripcion; }
    public int getCosto()          { return costo; }
    public int getImpacto()        { return impacto; }
    public int getTurno()          { return turno; }

    @Override
    public String toString() {
        return "Turno " + turno + " | " + nombre +
                " | Costo: " + costo +
                " | Impacto: +" + impacto + "%" +
                " | " + descripcion;
    }

    public static class AccionBuilder {

        private String nombre;
        private String descripcion;
        private int costo;
        private int impacto;
        private int turno;

        public AccionBuilder nombre(String nombre) {
            this.nombre = nombre;
            return this;
        }

        public AccionBuilder descripcion(String descripcion) {
            this.descripcion = descripcion;
            return this;
        }

        public AccionBuilder costo(int costo) {
            this.costo = costo;
            return this;
        }

        public AccionBuilder impacto(int impacto) {
            this.impacto = impacto;
            return this;
        }

        public AccionBuilder turno(int turno) {
            this.turno = turno;
            return this;
        }

        public AccionDetalle build() {
            AccionDetalle detalle = new AccionDetalle();
            detalle.nombre      = this.nombre;
            detalle.descripcion = this.descripcion;
            detalle.costo       = this.costo;
            detalle.impacto     = this.impacto;
            detalle.turno       = this.turno;
            return detalle;
        }
    }
}
