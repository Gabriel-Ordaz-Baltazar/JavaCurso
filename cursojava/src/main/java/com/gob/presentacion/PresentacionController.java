package com.gob.presentacion;

import java.util.Scanner;

public class PresentacionController {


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
    public void mostrarDetallePresentacion(){
        PresentacionPersona persona = new PresentacionPersona(  "Gabriel", 
                                            "Ordaz", 
                                            "Baltazar", 
                                            24,
                                            1.75, 
                                            "Mexico", 
                                            false);

        System.out.println("");
        System.out.println("*--------- 1) Presentacion/Detalle ----------*");
        System.out.println("Nombre: " + persona.getNombre());   
        System.out.println("Apellido Paterno: " + persona.getApellidoPaterno());
        System.out.println("Apellido Materno: " + persona.getApellidoMaterno());
        System.out.println("Edad: " + persona.getEdad());
        System.out.println("Altura: " + persona.getAltura());
        System.out.println("Pais de nacimiento: " + persona.getPaisNacimiento());
        System.out.println("Casado: " + (persona.isCasado() ? "Sí" : "No"));
        System.out.println("*--------------------------------------------*");
    }
    
    /*
        - Por: Gabriel Ordaz Baltazar 12/20/2026
        - Objetivo: Ejecutar la presentacion del autor
        - Precondiciones: Ninguna
     */
    @SuppressWarnings("UnnecessaryContinue")//Permite continuar con el bucle hasta que seleccione la opcion 2
    public void ejecutarPresentacion(){
        //Variables locales
        Scanner entrada = new Scanner(System.in);
        int opc;

        //Inicio
        while(true){

            mostrarPresentacion();
            System.out.println("Deseas ver el detalle? \n1) Si \n2) No, salir");
            System.out.print("Selecciona una opcion: ");

            try {
                opc = Integer.parseInt(entrada.nextLine().trim());
                if(opc == 1){

                    mostrarDetallePresentacion();
                
                }else if(opc == 2){
                    break;
                }
            } catch (NumberFormatException e) {                
                System.out.println("Ingresa un numero entero.");
                continue;//Continua con el bucle hasta que seleccione la opcion 2
            }  
        }

    }
}
