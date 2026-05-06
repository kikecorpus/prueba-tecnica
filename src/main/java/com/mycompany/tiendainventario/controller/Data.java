/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiendainventario.controller;

import com.mycompany.tiendainventario.model.Producto;
import java.util.ArrayList;


/**
 *
 * @author kikecorpus
 */
public class Data {
    
    private final ArrayList<Producto> productosList = new ArrayList<>();
    
    public void RegistrarProductoData(Producto producto){
        
        productosList.add(producto);
    
    }
    
    public ArrayList<Producto> ListarProductoData(){
        
        productosList.forEach(p -> System.out.println(p));
        
        return productosList;
    }

}
