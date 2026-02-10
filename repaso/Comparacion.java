/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repaso;
import java.util.Scanner;
/**
 *
 * @author user
 * Diseñar un algoritmo que lea dos números enteros e indique si el primer número es mayor, si el segundo es mayor o si ambos son iguales.
 */
public class Comparacion {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println(" Digite el primer numero :");
        int num1 = sc.nextInt();
        
        System.out.println(" Digite el segundo numero :");
        int num2 = sc.nextInt();
        
        if(num1 > num2){
            System.out.println(" El numero " +num1+ " es mayor");
        }else if (num2>num1){
            System.out.println(" El numero " +num2+ " es mayor");
        }else{
            System.out.println(" Los dos numeros son iguales");   
        }
    }
    
}
