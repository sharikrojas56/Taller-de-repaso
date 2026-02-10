/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repaso;
import java.util.Scanner;
/**
 *
 * @author user
 * El usuario ingresa un número y el programa muestra su tabla de multiplicar del 1 al 10.

 */
public class Multiplicar {

  
    public static void main(String[] args) {
        
        int multi = 0;
      Scanner sc = new Scanner(System.in);
        System.out.println(" Digite el numero para la tabla de multiplicar");
        int num = sc.nextInt();
        
        while(multi <10){
            multi++;
            int tabla = num * multi;
            System.out.println(+num+ " X " +multi+ " = " +tabla);
        }
        
    }
    
}
