/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package semana14;

/**
 *
 * @author USUARIO
 */
import java.util.Scanner;

public class PromedioNotas {

    // Función que calcula el promedio
    public static double calcularPromedio(double nota1, double nota2, double nota3) {
        double promedio = (nota1 + nota2 + nota3) / 3;
        return promedio;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la primera nota: ");
        double n1 = sc.nextDouble();

        System.out.print("Ingrese la segunda nota: ");
        double n2 = sc.nextDouble();

        System.out.print("Ingrese la tercera nota: ");
        double n3 = sc.nextDouble();

        double resultado = calcularPromedio(n1, n2, n3);

        System.out.println("El promedio es: " + resultado);
    }
}