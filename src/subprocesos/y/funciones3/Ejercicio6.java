/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package subprocesos.y.funciones3;

/**
 *
 * @author Milena Mishell Zambrano Alava
 */
public class Ejercicio6 {
 
    public static int obtenerNumero() {
        return (int) (Math.random() * 100) + 1;
    }

    public static void main(String[] args) {
        int numero = obtenerNumero();
        System.out.println("Número aleatorio generado: " + numero);
    }
}
