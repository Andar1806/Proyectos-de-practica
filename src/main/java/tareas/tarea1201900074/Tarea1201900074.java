/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package tareas.tarea1201900074;
import java.util.Scanner;
/**
 *
 * @author Andrés Sebastian Arévalo Mejia
 */
public class Tarea1201900074 {

    public static void main(String[] args) {
        System.out.println("DIAS DE LA SEMANA");
        
        Scanner sc = new Scanner(System.in);
        //Primer programa
        System.out.println("Ingrese el numero de dia que desea");
        int dia = sc.nextInt();
        
        switch(dia) {
            case 1:
                System.out.println("Lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miercoeles");
                break;
            case 4:
                System.out.println("Jueves");
                break;
            case 5:
                System.out.println("Viernes");
                break;
            case 6: 
                System.out.println("Sabado");
                break;
            case 7:
                System.out.println("Domingo");
                break;
            default:
                System.out.println("Opcion no encontrada");
                     
        }
        
        //Segundo programa
        System.out.println("PAR E IMPAR");
        System.out.println("Ingrese otro numero");
        int numero = sc.nextInt();
        if (numero % 2 == 0 ){
            System.out.println("El numero " + numero + " es par");
        } else {System.out.println("El numero " + numero + " Es impar");
        }
        }
    }

