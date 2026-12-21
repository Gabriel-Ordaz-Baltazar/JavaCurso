package com.gob.menuTerminal;

import java.util.Scanner;

import com.gob.presentacion.PresentacionController;

public class MenuTerminal {
    

    /*  
        - Por: Gabriel Ordaz Baltazar 12/20/2026
        - Objetivo: Mostrar el menu de navegacion del programa 
        - Precondiciones: Ninguna
    */
    public void mostrarMenu(){
        System.out.println("Instrucciones: Digite el numero de la opcion a la que dedesea ingresar");
        System.out.println("");

        System.out.println("*------------------------------*");
        System.out.println("*------MENU DE NAVEGACION------*");
        System.out.println("*------------------------------*");
        System.out.println("* 1) Presentacion              *");
        System.out.println("* 2) Salir                     *");
        System.out.println("*------------------------------*");
    }


    /*  
        - Por: Gabriel Ordaz Baltazar 12/20/2026
        - Objetivo: Finalizar el programa cuando se seleccione la opcion salir 
        en Menu
        - Precondiciones: Ninguna
    */
    public void programaTerminal(){
        //Variables locales
        Scanner entrada = new Scanner(System.in);
        int opc;
        
        //Inicio
        // El menú se repite hasta que un return termina programaTerminal().
        while (true) {
            System.out.println("");
            System.out.println("Curso de Java desde Cero");
            
            mostrarMenu();
            System.out.print("Selecciona una opcion: ");

            try {
                // nextLine() lee toda la línea y trim() quita los espacios de los extremos.
                // parseInt() convierte el texto en un entero.
                opc = Integer.parseInt(entrada.nextLine().trim());

                // Llamamos a controladorOpciones() para manejar la opción elegida.
                controladorOpciones(opc);

            } catch (NumberFormatException e) {                
                // La conversión falla con entradas como "hola", "1.5" o una línea vacía.
                System.out.println("Ingresa un numero entero.");
                
                // Volvemos al inicio del ciclo sin usar opc, que quedó sin valor.
                continue;
            }

            // Si el usuario elige salir, return devuelve el control a main().
            if (opc == 2) {
                return;
            }  
        }
    }


    /*
        - Por: Gabriel Ordaz Baltazar 12/20/2026
        - Objetivo: Controlar las opciones del menu de navegacion
        - Precondiciones: Tener la opcion seleccionada por el usuario en el menu de navegacion 
     */
    public static void controladorOpciones(Integer opc){
        switch(opc){
            case 1:
                PresentacionController presentacion = new PresentacionController();
                presentacion.ejecutarPresentacion();
            break;
            
            case 2:
                System.out.println("Saliendo del programa...");
            break;

            default:
                System.out.println("Opcion no valida");
                break;
        }
    }


}
