package Ejercicio06;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Número 1: ");
            double a = sc.nextDouble();

            System.out.print("Número 2: ");
            double b = sc.nextDouble();

            System.out.println("Resultado: " + (a / b));

        } catch (ArithmeticException e) {
            System.out.println("No se puede dividir entre cero.");
        }
    }
}
