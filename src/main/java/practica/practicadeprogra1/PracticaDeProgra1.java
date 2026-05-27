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
        System.out.println("-----------------------------------------------------");
        System.out.println("------------------Calculadora basica-----------------");
        System.out.println("-----------------------------------------------------");
        
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicacion");
        System.out.println("4. Division");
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
              break;
          case 2:
              System.out.println("RESTA");
              System.out.println("Ingrese su primer numero");
              double Num4 = sc.nextDouble();
              System.out.println("Ingerese su segundo numero");
              double Num5 = sc.nextDouble();
              double Num6 = (Num4 - Num5);
              System.out.println("Resultado: " + Num6);
              break;
          case 3:
              System.out.println("MULTIPLICACION");
              System.out.println("Ingrese su primer numero");
              double Num7 = sc.nextDouble();
              System.out.println("Ingrese su segundo numero");
              double Num8 = sc.nextDouble();
              double Num9 = (Num7 * Num8);
              System.out.println("Resultado: " + Num9);
              break;
          case 4:
              System.out.println("DIVISION");
              System.out.println("Ingrese su primer numero");
              double Num10 = sc.nextDouble();
              System.out.println("Ingrese su segundo numero");
              double Num11 = sc.nextDouble();
              double Num12 = (Num10 / Num11);
              System.out.println("Resultado:" + Num12);
              break;
          default:
              System.out.println("Opción no encontrada");
              
      }
    }
}
