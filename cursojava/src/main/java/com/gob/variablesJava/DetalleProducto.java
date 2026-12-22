package com.gob.variablesJava;

public class DetalleProducto {
    private String  nombreProducto;
    private Double  precioProducto;
    private int     cantidadProducto;
    private boolean isDisponible;

    public DetalleProducto(String nombreProducto, Double precioProducto, int cantidadProducto, boolean isDisponible) {
        this.nombreProducto = nombreProducto;
        this.precioProducto = precioProducto;
        this.cantidadProducto = cantidadProducto;
        this.isDisponible = isDisponible;
    }

    public DetalleProducto(){

    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public Double getPrecioProducto() {
        return precioProducto;
    }

    public void setPrecioProducto(Double precioProducto) {
        this.precioProducto = precioProducto;
    }

    public int getCantidadProducto() {
        return cantidadProducto;
    }

    public void setCantidadProducto(int cantidadProducto) {
        this.cantidadProducto = cantidadProducto;
    }

    public boolean isDisponible() {
        return isDisponible;
    }

    public void setDisponible(boolean isDisponible) {
        this.isDisponible = isDisponible;
    }
}
