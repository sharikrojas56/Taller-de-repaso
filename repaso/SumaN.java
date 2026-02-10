/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repaso;
import java.util.Scanner;
/**
 *
 * @author user
 * Diseñar un algoritmo que sume los primeros N números naturales, donde N es ingresado por el usuario.
 */
public class SumaN {
    
    public static void main(String[] args) {
        
       Scanner sc = new Scanner(System.in);
        System.out.println(" Digite el numero");
        int num = sc.nextInt();
        
        int suma = 0;
        for(int cont = 0; cont <= num; cont++){
           suma += cont;
        }
       
        System.out.println(" La suma de los primeros numeros del numero " +num+ " es: " +suma);
    }
    
}
