/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package subprocesos.y.funciones3;

import java.util.Scanner;

/**
 *
 * @author Milena Mishell Zambrano Alava
 */
public class Ejercicio9 {

    public static double calcularPromedio(double n1, double n2, double n3) {
        return (n1 + n2 + n3) / 3;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la primera nota: ");
        double n1 = sc.nextDouble();
        System.out.print("Ingrese la segunda nota: ");
        double n2 = sc.nextDouble();
        System.out.print("Ingrese la tercera nota: ");
        double n3 = sc.nextDouble();

        double promedio = calcularPromedio(n1, n2, n3);
        System.out.println("Promedio: " + promedio);

        if (promedio >= 7) {
            System.out.println("El estudiante aprobó.");
        } else {
            System.out.println("El estudiante no aprobó.");
        }

        sc.close();
    }    
}
