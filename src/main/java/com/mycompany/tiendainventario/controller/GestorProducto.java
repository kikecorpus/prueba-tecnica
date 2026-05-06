
package com.mycompany.tiendainventario.controller;

import static com.mycompany.tiendainventario.controller.Validaciones.validarBlank;
import static com.mycompany.tiendainventario.controller.Validaciones.validarPrecio;
import static com.mycompany.tiendainventario.controller.Validaciones.validarStock;
import com.mycompany.tiendainventario.model.Producto;
import java.util.ArrayList;


public class GestorProducto {
    
    Data data = new Data();
    
    public Producto RegistrarProducto(){
        
        
        String nombre = validarBlank("Por favor ingrese nombre del producto");
        Double precio = validarPrecio("Por favor ingrese el precio");
        int stock = validarStock("Por favor ingrese el stock");
        
        Long id = (long) data.ListarProductoData().size() + 1;
        
        Producto producto = new Producto(id,nombre, precio, stock);
        
        data.RegistrarProductoData(producto);
        return producto;
    }
    
    public ArrayList<Producto> ListarProducto(){
         ArrayList<Producto> listaProductos = data.ListarProductoData();
         return listaProductos;
    }
    public void ActualizarProducto(){
        
        
        String nombre = validarBlank("Por favor ingrese nombre del producto");
        Double precio = validarPrecio("Por favor ingrese el precio");
        int stock = validarStock("Por favor ingrese el stock");
        
        
    }

    
}
