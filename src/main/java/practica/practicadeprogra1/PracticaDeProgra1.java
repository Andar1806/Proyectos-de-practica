/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package practica.practicadeprogra1;
import java.util.Scanner;

/**
 *
 * @author andre
 */
public class PracticaDeProgra1 {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingrese su numero:");
        int numero = sc.nextInt();
        
        if (numero >=0) {
            System.out.println("El numero " + numero + " es POSITIVO");
        } else {System.out.println("El numero " + numero + "es NEGATIVO");
        
        }
      
      System.out.println("Ingrese su edad:");
      int edad = sc.nextInt();
      
      if (edad >=18){
          System.out.println("Puede votar");
      }  
    }
}
