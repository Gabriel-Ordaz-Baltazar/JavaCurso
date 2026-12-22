package com.gob.variablesJava;

import java.util.Scanner;

/*
    Se debe crear varias variables para almacenar el detalle de un producto
    - Nombre del producto (String)
    - Precio del producto (double)
    - Cantidad del producto (int)
    - Indicar si el producto esta disponible (boolean)

    Debe asignarse valores a estas variables, mostrarlas y modificar en consola.
 */
public class DetalleProductoController {

    /*
        - Por: Gabriel Ordaz Baltazar 12/20/2026
        - Objetivo: Crear un nuevo Prducto y devolverlo como objeto DetalleProducto
        - Precondiciones: Ninguna
     */
    public DetalleProducto crearDetalleProducto(){
        //Variables locales
        Scanner entrada = new Scanner(System.in);
        String  nombreProducto;
        Double  precioProducto;
        int     cantidadProducto;
        boolean isDisponible;
        
        //Inicio
        System.out.println("Ingrese el nombre del producto: ");
        nombreProducto = entrada.nextLine();

        System.out.println("Ingrese el precio del producto: ");
        precioProducto = Double.valueOf(entrada.nextLine().trim());
        
        System.out.println("Ingrese la cantidad del producto: ");
        cantidadProducto = Integer.parseInt(entrada.nextLine().trim());
        
        System.out.println("Ingrese si el producto esta disponible (true/false): ");
        isDisponible = Boolean.parseBoolean(entrada.nextLine().trim());

        DetalleProducto detalleProducto = new DetalleProducto(  nombreProducto, 
                                                                precioProducto, 
                                                                cantidadProducto, 
                                                                isDisponible);
        
        return detalleProducto;
    }


    /*
        - Por: Gabriel Ordaz Baltazar 12/20/2026
        - Objetivo: Manejar toda la logica de Producto y sus opciones
        - Precondiciones: Ninguna
    */
    @SuppressWarnings("UnnecessaryContinue")
    public void ejecutarProducto(){
        //Variables locales
        Scanner entrada = new Scanner(System.in);
        int opc;
        DetalleProducto detalleProducto = new DetalleProducto();
        DetalleProductoVista detalleProductoVista = new DetalleProductoVista();
        
        //Inicio
        while(true){
            detalleProductoVista.menuProducto();
            try {
                opc = Integer.parseInt(entrada.nextLine().trim());
                switch (opc) {
                    case 1:
                        System.out.println("");
                        detalleProductoVista.menuOrigen();
                        detalleProductoVista.TituloCerearProducto();
                        detalleProducto = crearDetalleProducto();
                    break;

                    case 2:
                        System.out.println("");

                        detalleProductoVista.menuOrigen();
                        detalleProductoVista.TituloMostrarProducto();

                        if(detalleProducto.getNombreProducto() != null) {
                            detalleProductoVista.mostrarProducto(detalleProducto);
                        }else {
                            System.out.println("No se ha creado ningún producto aún.");
                        }
                    break;
                    
                    case 3:
                        //variables locales
                        int campoModificar;
                        System.out.println("");

                        detalleProductoVista.menuOrigen();
                        detalleProductoVista.tituloModificarProducto();
                        detalleProductoVista.menuModificarProducto();

                        campoModificar = Integer.parseInt(entrada.nextLine().trim());

                        if(detalleProducto.getNombreProducto() == null) {
                            System.out.println("No se ha creado ningún producto aún. Por favor, cree un producto primero.");
                            continue;

                        }else{
                            switch (campoModificar) {
                                case 1:
                                    System.out.println("Ingrese el nuevo nombre del producto: ");
                                    detalleProducto.setNombreProducto(entrada.nextLine());
                                break;

                                case 2:
                                    System.out.println("Ingrese el nuevo precio del producto: ");
                                    detalleProducto.setPrecioProducto(Double.valueOf(entrada.nextLine().trim()));
                                break;

                                case 3:
                                    System.out.println("Ingrese la nueva cantidad del producto: ");
                                    detalleProducto.setCantidadProducto(Integer.parseInt(entrada.nextLine().trim()));
                                break;

                                case 4:
                                    System.out.println("Ingrese si el producto esta disponible (true/false): ");
                                    detalleProducto.setDisponible(Boolean.parseBoolean(entrada.nextLine().trim()));
                                break;
                            
                                default:
                                    throw new AssertionError();
                            }
                        }
                    break;

                    case 4:
                        System.out.println("Saliendo del programa...");
                        return;
                    
                    default:
                        throw new AssertionError();
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número válido.");
                continue;
            }
        }
    }
}
