package com.gob.variablesJava;

public class DetalleProductoVista {
    /*
        - Por: Gabriel Ordaz Baltazar 12/20/2026
        - Objetivo: Mostrar el Menu de origen del programa
        - Precondiciones: Ninguna
     */
    public void menuOrigen(){
        System.out.println("*------------------------------*");
        System.out.println("* 2) Variables Java            *");
        System.out.println("*------------------------------*");
    }


    /*
        - Por: Gabriel Ordaz Baltazar 12/20/2026
        - Objetivo: Mostrar el menu de navegacion del programa 
        - Precondiciones: Ninguna
     */
    public void menuProducto(){
        menuOrigen();
        System.out.println("*------------------------------*");
        System.out.println("* Detalle Producto             *");
        System.out.println("*------------------------------*");
        System.out.println("* 1) Crear producto            *");
        System.out.println("* 2) Mostrar producto          *");
        System.out.println("* 3) Modificar producto        *");
        System.out.println("* 4) Salir                     *");
        System.out.println("*------------------------------*");

    }

    /*
        - Por: Gabriel Ordaz Baltazar 12/20/2026
        - Objetivo: Mostrar el titulo de la opcion Crear Producto
        - Precondiciones: Ninguna
    */
    public void TituloCerearProducto(){
        System.out.println("*------------------------------*");
        System.out.println("* 1) Crear producto            *");
        System.out.println("*------------------------------*");
    }

    /*
        - Por: Gabriel Ordaz Baltazar 12/20/2026
        - Objetivo: Mostrar el titulo de la opcion Mostrar Producto
        - Precondiciones: Ninguna
    */
    public void TituloMostrarProducto(){
        System.out.println("*------------------------------*");
        System.out.println("* 2) Mostrar producto          *");
        System.out.println("*------------------------------*");
    }

    public void mostrarProducto(DetalleProducto detalleProducto){
        System.out.println("Nombre del producto: " + detalleProducto.getNombreProducto());
        System.out.println("Precio del producto: " + detalleProducto.getPrecioProducto()); 
        System.out.println("Cantidad del producto: " + detalleProducto.getCantidadProducto());
        System.out.println("Disponible: " + (detalleProducto.isDisponible() ? "Sí" : "No"));
    }

    public void tituloModificarProducto(){
        System.out.println("*------------------------------*");
        System.out.println("* 3) Modificar producto        *");
        System.out.println("*------------------------------*");
    }

    public void menuModificarProducto(){

        System.out.println("* 1) Modificar nombre          *");
        System.out.println("* 2) Modificar precio          *");
        System.out.println("* 3) Modificar cantidad        *");
        System.out.println("* 4) Modificar disponibilidad  *");
        System.out.println("*------------------------------*");
    }
}
