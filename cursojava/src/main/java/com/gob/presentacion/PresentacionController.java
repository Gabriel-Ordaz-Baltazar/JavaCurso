package com.gob.presentacion;

import java.util.Scanner;

public class PresentacionController {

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
        PresentacionVista vista = new PresentacionVista();

        //Inicio
        while(true){

            vista.mostrarPresentacion();
            System.out.println("Deseas ver el detalle? \n1) Si \n2) No, salir");
            System.out.print("Selecciona una opcion: ");

            try {
                opc = Integer.parseInt(entrada.nextLine().trim());
                if(opc == 1){

                    PresentacionPersona persona = new PresentacionPersona();  
                    
                    // Asignar valores a los atributos de la persona
                    persona.setNombre           ("Gabriel" );
                    persona.setApellidoPaterno  ("Ordaz");
                    persona.setApellidoMaterno  ("Baltazar");
                    persona.setEdad             (24);
                    persona.setAltura           (1.75);
                    persona.setPaisNacimiento   ("Mexico");
                    persona.setCasado           (false);

                    vista.mostrarDetallePresentacion(persona);  
                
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
