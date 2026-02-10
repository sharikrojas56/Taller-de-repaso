/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repaso;
import java.util.Scanner;
/**
 *
 * @author user
 * Un estudiante aprueba si su nota es mayor o igual a 60.
El programa debe mostrar si el estudiante aprueba o reprueba según su calificación.
 */
public class Aprobado {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println(" Digite la nota que obtuvo : ");
        int nota = sc.nextInt();
        
        if(nota >= 60){
            System.out.println(" Usted ha aprobado!!!");
        }else{
            System.out.println(" Usted ha desaprobado :(");
        }
        
    }
    
}
