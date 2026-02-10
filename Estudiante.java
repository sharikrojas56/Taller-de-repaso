/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repaso;
import java.util.Scanner;
/**
 *
 * @author user
 * Diseñar una clase Estudiante que tenga como atributos: nombre, curso matriculado y tres calificaciones.
El programa debe permitir crear un estudiante, calcular su promedio y mostrar si aprueba o reprueba
 */
public class Estudiante {
    String nombre;
    String curso;
    double nota1;
    double nota2;
    double nota3;

    public double calcularPromedio() {
        return (nota1 + nota2 + nota3) / 3;
    }

    public String estado() {
        if (calcularPromedio() >= 3.0) {
            return "Aprueba";
        } else {
            return "Reprueba";
        }
    }
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Estudiante est = new Estudiante();

        System.out.print("Digite el nombre del estudiante: ");
        est.nombre = sc.nextLine();

        System.out.print("Digite el curso matriculado: ");
        est.curso = sc.nextLine();

        System.out.print("Digite la nota 1: ");
        est.nota1 = sc.nextDouble();

        System.out.print("Digite la nota 2: ");
        est.nota2 = sc.nextDouble();

        System.out.print("Digite la nota 3: ");
        est.nota3 = sc.nextDouble();

        System.out.println(" ESTUDIANTE CREADO ");
        System.out.println("Estudiante: " + est.nombre);
        System.out.println("Curso: " + est.curso);
        System.out.println("Promedio: " + est.calcularPromedio());
        System.out.println("Estado: " + est.estado());
    }
}

    
