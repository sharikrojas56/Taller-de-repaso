/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repaso;
import java.util.Scanner;
/**
 *
 * @author user
 * Diseñar un algoritmo que almacene 10 números en un arreglo y calcule el promedio, el número mayor y el menor.
 */
public class PromedioArre {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int numeros[] = new int[10];
        int suma = 0;
        
        for (int cont = 0; cont < 10; cont++) {
            System.out.println("Digite 10 numeros:");
            numeros[cont] = sc.nextInt();
            suma += numeros[cont];
        }
        
        int mayor = numeros[0];
        int menor = numeros[0];

 
        for (int cont = 0; cont < 10; cont++) {
            if (numeros[cont] > mayor) {
                mayor = numeros[cont];
            }
            if (numeros[cont] < menor) {
                menor = numeros[cont];
            }
        }

        double promedio = suma / 10;

        System.out.println("Promedio: " + promedio);
        System.out.println("Mayor: " + mayor);
        System.out.println("Menor: " + menor);
    }
}

    

