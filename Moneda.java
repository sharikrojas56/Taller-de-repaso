/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repaso;
import java.util.Scanner;
/**
 *
 * @author user
 * Crear un algoritmo que reciba una cantidad de dinero en dólares y la convierta a euros, sabiendo que 1 dólar equivale a 0.92 euros.
 */
public class Moneda {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Digite la cantidad de dolares : ");
        double dolares = sc.nextDouble();
       
        double euros = dolares * 0.92;
        
        System.out.println(" Los " +dolares+ "dolares a euros es : " + euros);
    }
    
}
