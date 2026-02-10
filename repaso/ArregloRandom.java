/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repaso;
  
import java.util.Scanner;
import java.util.Random;
/**
 *
 * @author user
 * Búsqueda de un valor en un arreglo
Dado un arreglo de números generado automaticamente, el usuario ingresa un valor y el programa debe indicar si dicho valor existe o no dentro del arreglo.
 */
public class ArregloRandom {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        int numeros[] = new int[10];
        boolean encontrado = false;

        
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = rd.nextInt(20) + 1; 
        }
        System.out.print("Digite el numero que desea buscar: ");
        int buscar = sc.nextInt();

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == buscar) {
                encontrado = true;
                break;
            }
        }

        if (encontrado) {
            System.out.println("El numero SI existe en el arreglo");
        } else {
            System.out.println("El numero NO existe en el arreglo");
        }
    }
}

