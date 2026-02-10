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
 * Un trabajador recibe un pago fijo por hora.
    El programa debe solicitar la cantidad de horas trabajadas en la semana y el pago por hora, y calcular el salario semanal total.
 */
public class Salario {

    
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       
        System.out.println(" Digite las horas trabajadas:  ");
        int horasTrabajadas = sc.nextInt();
        
        System.out.println(" Digite el valor por hora trabajada: ");
        double valorHora = sc.nextDouble();
        
        double salario = (horasTrabajadas * valorHora)*7;
        
        System.out.println(" El salario semanal del empleado es: " +salario);
    }
    
}
