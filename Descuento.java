/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repaso;
import java.util.Scanner;
/**
 *
 * @author user
 * Si el monto de una compra es mayor a 100, se aplica un 10% de descuento.
El algoritmo debe mostrar el total a pagar.3
 * 
 */
public class Descuento {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println(" Digite el monto de la compra");
        double monto = sc.nextDouble();
        
        if(monto > 100){
            double descuento = monto*0.10;
            double pagoFinal = monto-descuento;
            System.out.println(" El total a pagar con descuento es : " +pagoFinal);
        }else{
            System.out.println("No hay descuento");
        } 
    }
    
}
