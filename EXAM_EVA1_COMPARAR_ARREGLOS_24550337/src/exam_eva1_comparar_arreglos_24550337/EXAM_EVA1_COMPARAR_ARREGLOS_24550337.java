/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exam_eva1_comparar_arreglos_24550337;

import java.util.Scanner;

/**
 *
 * @author bisonte
 */
public class EXAM_EVA1_COMPARAR_ARREGLOS_24550337 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      
        int arreglo[];
        int arreglo2[];
        int tamaño=0;
        System.out.println("Ingrese el tamano de los arreglos");
        Scanner captura = new Scanner(System.in);
        tamaño=captura.nextInt();
        arreglo= new int [tamaño];
        arreglo2= new int [tamaño];
        
       for(int i=0; i<arreglo.length; i++){
            int save=0;
            System.out.println("Ingrese el contenido del arreglo 1 posicion ["+i+"]"); 
            save=captura.nextInt();
            arreglo[i]=save;
            
            System.out.println("Ingrese el contenido del arreglo 2 posicion ["+i+"]"); 
            save=captura.nextInt();
            arreglo2[i]=save;
            
       
       }
       
        System.out.print("Arreglo 1:");
        
       for (int i=0; i<arreglo.length; i++){
            System.out.print("["+arreglo[i]+"]");
             
       }
       
       System.out.println("");
       System.out.print("Arreglo 2:");
       
       for (int i=0; i<arreglo2.length; i++){
            System.out.print("["+arreglo2[i]+"]");
            
       }
       
        System.out.println("");
        System.out.println("");
        
        for (int i=0; i<arreglo.length; i++){
        
        System.out.println("El arreglo ["+i+"]"+" y el arreglo 2 ["+i+ "] = " +compararArreglos(arreglo[i],arreglo2[i]));
        
        }
        
        
    }
    
    public static boolean compararArreglos(int i , int j ){
        
    boolean Iguales= false;
    
        if (i==j){
        
        Iguales= true; 
       
        return Iguales;
        
        }else{
          return Iguales;
        
        }
   
    }
}
