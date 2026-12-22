package com.gob.presentacion;

public class PresentacionVista {
    /*
        - Por: Gabriel Ordaz Baltazar 12/20/2026
        - Objetivo: Mostrar la presentacion del autor
        - Precondiciones: Ninguna
    */
    public void mostrarPresentacion(){

        System.out.println("");
        System.out.println("");

        System.out.println("*------------------------------------*");
        System.out.println("*--------- 1) Presentacion ----------*");
        System.out.println("* Nombre: Ing.Gabriel Ordaz Baltazar *");
        System.out.println("* Fecha nacimiento: 10/30/1999       *");
        System.out.println("* Pais: Mexico                       *");
        System.out.println("*------------------------------------*");
    }


    /*
        - Por: Gabriel Ordaz Baltazar 12/20/2026
        - Objetivo: Mostrar el detalle de la presentacion del autor
        - Precondiciones: Ninguna
    */
    public void mostrarDetallePresentacion(PresentacionPersona persona){

        System.out.println("");
        System.out.println("*--------- 1) Presentacion/Detalle ----------*");
        System.out.println("Nombre: "               + persona.getNombre());   
        System.out.println("Apellido Paterno: "     + persona.getApellidoPaterno());
        System.out.println("Apellido Materno: "     + persona.getApellidoMaterno());
        System.out.println("Edad: "                 + persona.getEdad());
        System.out.println("Altura: "               + persona.getAltura());
        System.out.println("Pais de nacimiento: "   + persona.getPaisNacimiento());
        System.out.println("Casado: "               + (persona.isCasado() ? "Sí" : "No"));
        System.out.println("*--------------------------------------------*");
    }    
}
