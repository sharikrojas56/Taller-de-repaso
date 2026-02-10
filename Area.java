/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repaso;
import java.util.Scanner;
/**
 *
 * @author user
 * Diseñar un algoritmo que reciba la base y la altura de un rectángulo y muestre su área y su perímetro.
 */
public class Area {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Digite la base del Rectangulo: ");
        double base = sc.nextDouble();
        
        System.out.println(" Digite la altura del Rectangulo: ");
        double altura = sc.nextDouble();
        
        double area = base * altura;
        double perimetro = 2*(base+altura);
        
        System.out.println(" El area del rectangulo es: " +area+ " y su perimetro es: " +perimetro);
    }
    
}
