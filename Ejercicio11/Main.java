package Ejercicio11;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese su edad: ");
        int edad = sc.nextInt();

        if (edad <= 12) {
            System.out.println("Niño");
        }
        else if (edad <= 17) {
            System.out.println("Adolescente");
        }
        else {
            System.out.println("Adulto");
        }
    }
}
