package Ejercicio05;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Ingrese edad: ");
            int edad = sc.nextInt();

            if (edad <= 0) {
                throw new Exception();
            }

            System.out.println("Edad válida");
        }
        catch (Exception e) {
            System.out.println("Edad incorrecta");
        }
    }
}