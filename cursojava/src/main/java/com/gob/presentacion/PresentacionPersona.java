package com.gob.presentacion;

public class PresentacionPersona {
    private String  nombre;
    private String  apellidoPaterno;
    private String  apellidoMaterno;
    private int     edad;
    private double  altura;
    private String  paisNacimiento;
    private boolean isCasado;

    public PresentacionPersona(String nombre, String apellidoPaterno, String apellidoMaterno, int edad, double altura, String paisNacimiento, boolean casado) {
        this.nombre = nombre;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.edad = edad;
        this.altura = altura;
        this.paisNacimiento = paisNacimiento;
        this.isCasado = casado;
    }

    public PresentacionPersona(){

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public String getPaisNacimiento() {
        return paisNacimiento;
    }

    public void setPaisNacimiento(String paisNacimiento) {
        this.paisNacimiento = paisNacimiento;
    }

    public boolean isCasado() {
        return isCasado;
    }

    public void setCasado(boolean isCasado) {
        this.isCasado = isCasado;
    }

}
