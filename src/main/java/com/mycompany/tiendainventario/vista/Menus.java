
package com.mycompany.tiendainventario.vista;

import static com.mycompany.tiendainventario.controller.Validaciones.validarMenu;
import java.util.Scanner;


public class Menus {
    
    public static int menuPrincpal(){
        
        
        return validarMenu(1,6, """
               ----------------------------------
               --------- MENU PRINCIPAL ---------
               ----------------------------------
               Por favor selecciona la opcion que
               deseas: 
               
                    1.Registrar producto
                    2.Listar productos
                    3.Buscar producto por ID
                    4.Actualizar precio o stock
                    5.Eliminar producto
                    6.Salir
               -----------------------------------
               """);
   
        
    }
    
}
