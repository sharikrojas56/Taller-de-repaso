/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repaso;
import java.util.Scanner;
/**
 *
 * @author user
 * Un estudiante tiene tres calificaciones.
El programa debe calcular y mostrar el promedio final.
 */
public class Promedio {
  
    public static void main(String[] args) {
        
    double nota1 = 4;
    double nota2 = 4;
    double nota3 = 4;
    
    double promedio = (nota1 + nota2 + nota3)/3;

        Scanner sc = new Scanner(System.in);
        System.out.println(" El promedio del estudiante es: " + promedio);
        
    }
    
}
