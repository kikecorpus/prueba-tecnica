
package com.mycompany.tiendainventario.controller;

import java.util.Scanner;

public class Validaciones {
   /**
    * 3. Validaciones mínimas
    No permitir nombres vacíos - listo
    No permitir precios negativos o cero - listo
    No permitir stock negativo- pendiente
    Validar entradas incorrectas en menú (InputMismatchException o similar) listo 
    */
    
    public static  Double validarPrecio(String mensaje){

            double precio = 0; 

            try{
                System.out.println(mensaje);
                precio = new Scanner(System.in).nextDouble();

                while (precio == 0 || precio < 0 ){
                    System.out.println("El precio no puede ser 0 o un numero negativo");
                    precio = new Scanner(System.in).nextDouble();
                }

                return precio;

            }catch(Exception e){
                    System.out.println("el dato ingresado debe ser un numero");
                    }
          return precio;  
        }
    
    public static String validarBlank(String mensaje){
        
        String nombre = "";
        
        try{
            System.out.println(mensaje);
            nombre = new Scanner(System.in).nextLine(); 
            
            while(nombre.isBlank()|| nombre.isEmpty()){
                
                System.out.println("El campo no puede estar vacio");
                nombre = new Scanner(System.in).nextLine();
            }
            
            
            return nombre;
              
        }catch (Exception e) {
                 System.out.println("**** Ingrese texto ****");
                }  
        
        
        return nombre;
        
    }
    
    public static int validarMenu(int minV,int maxV, String mensaje){
        
        int op = 0;
        try{
 
            System.out.println(mensaje);
        
           op = new Scanner(System.in).nextInt(); 
            
            while (op>maxV || op<minV){
            
            System.out.println("Ingresa una opcion valida");
            op = new Scanner(System.in).nextInt(); 
            }
            
             return op;
            
        }catch (Exception e) {
                 System.out.println("**** Solo se admiten numeros ****");
                }  
        return op;
        
        }
    
    public static  int validarStock(String mensaje){
        
        int stock = 0; 
       
        try{
            System.out.println(mensaje);
            stock = new Scanner(System.in).nextInt();
            
            while (stock < 0 ){
                System.out.println("El stock no puede ser un  numero negativo");
                stock = new Scanner(System.in).nextInt();
            }
            
            return stock;
        
        }catch(Exception e){
                System.out.println("el dato ingresado debe ser un numero");
                }
      return stock;  
    }
    
}
