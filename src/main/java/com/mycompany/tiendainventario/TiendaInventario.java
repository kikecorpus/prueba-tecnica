
package com.mycompany.tiendainventario;

import com.mycompany.tiendainventario.controller.GestorProducto;
import com.mycompany.tiendainventario.model.Producto;
import com.mycompany.tiendainventario.vista.Menus;
import java.util.ArrayList;



public class TiendaInventario {

    public static void main(String[] args) {
        
        GestorProducto gestor = new GestorProducto();
        ArrayList<Producto> productos = new ArrayList();
        int opc;
        
        boolean boleano = true;
        while(boleano){
        opc = Menus.menuPrincpal();
        
        switch(opc){
            case 1 -> { gestor.RegistrarProducto();}
            case 2 -> {gestor.ListarProducto();}
            case 6 -> {boleano = false;}
        
        }
        }
        
    }
}
