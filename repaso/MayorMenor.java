/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repaso;
import java.util.Scanner;
/**
 *
 * @author user
 * El usuario ingresará varios números hasta ingresar -1.
El programa debe mostrar el número mayor y el número menor de todos los valores ingresados.
 * 
 */
public class MayorMenor {

    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        System.out.println(" Digite los numeros");
        int num = sc.nextInt();

        if (num != -1) {
        int mayor = num;
        int menor = num;

        while (num != -1) {
            mayor = Math.max(mayor, num);
            menor = Math.min(menor, num);
            num = sc.nextInt();
        }

        System.out.println("Mayor: " + mayor);
        System.out.println("Menor: " + menor);

        }  
        }
      
    }
    

