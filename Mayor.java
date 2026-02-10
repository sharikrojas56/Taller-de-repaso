/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repaso;
import java.util.Scanner;
/**
 *
 * @author user
 * 
 * Diseñar un algoritmo que lea tres números distintos y muestre cuál es el mayor.
 */
public class Mayor {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Digite el numero 1: ");
        int num1 = sc.nextInt();
        System.out.println(" Digite el numero 2: ");
        int num2 = sc.nextInt();
        System.out.println(" Digite el numero 3: ");
        int num3 = sc.nextInt();
        
        if(num1 > num2 && num1 > num3){
            System.out.println(" El numero " +num1+ " Es mayor ");
        }else if (num2 > num3){
            System.out.println(" El numero " +num2+ " Es mayor");
        }else{
            System.out.println(" El numero " +num3+ " Es mayor");
        }
    }
    
}
