
package com.mycompany.tiendainventario.model;


public class Producto {

   Long id; 
   String nombre;
   Double precio;
   int stock; 

    public Producto(Long id, String nombre, Double precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Producto: " + 
                "\nid=" + id +
                "\nnombre=" + nombre +
                "\nprecio=" + precio +
                "stock=" + stock;
    }
    
    public Long getId() { 
        return id;
    }
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

   
}
