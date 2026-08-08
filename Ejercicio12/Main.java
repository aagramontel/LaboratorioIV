package Ejercicio12;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Sumar");
        System.out.println("2. Restar");

        System.out.print("Seleccione una opción: ");
        int opcion = sc.nextInt();

        System.out.print("Ingrese el primer número: ");
        int n1 = sc.nextInt();

        System.out.print("Ingrese el segundo número: ");
        int n2 = sc.nextInt();

        switch (opcion) {

            case 1:
                System.out.println("Resultado: " + (n1 + n2));
                break;

            case 2:
                System.out.println("Resultado: " + (n1 - n2));
                break;

            default:
                System.out.println("Opción inválida");
        }
    }
}