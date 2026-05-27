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
        
        //Programa negativo-positivo
        System.out.println("Ingrese su numero:");
        int numero = sc.nextInt();
        
        if (numero >=0) {
            System.out.println("El numero " + numero + " es POSITIVO");
        } else {System.out.println("El numero " + numero + "es NEGATIVO");
        
        }
      
      //Programa edad para votar  
      System.out.println("Ingrese su edad:");
      int edad = sc.nextInt();
      
      if (edad >=18){
          System.out.println("Puede votar");
      }  
      
      //Calculadora básica
      int opcion = sc.nextInt();
      
      switch (opcion){
          case 1:
              System.out.println("SUMA");
              System.out.println("Ingrese su primer numero");
              double Num1 = sc.nextDouble();
              System.out.println("Ingrese su segundo numero:");
              double Num2 = sc.nextDouble();
              double Num3 = (Num1 + Num2);
              System.out.println("Resultado: " + Num3);
          case 2:
              
      }
    }
}
