/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repaso;
import java.util.Scanner;
/**
 *
 * @author user
 * El programa debe pedir números hasta que el usuario ingrese 0.
Al final, debe mostrar cuántos números fueron positivos y cuántos fueron negativos.
* PENDIENTE
 */


public class PosNeg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        int pos = 0;
        int neg = 0;

        System.out.println("Digite un numero (0 para terminar):");
        int num = sc.nextInt();

        while (num != 0) {

            if (num > 0) {
                pos = pos + 1;
            } else {
                neg = neg + 1;
            }

            num = sc.nextInt();
        }

        System.out.println("Positivos: " + pos);
        System.out.println("Negativos: " + neg);

      
    }
}


