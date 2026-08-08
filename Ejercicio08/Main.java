package Ejercicio08;

public class Main {
    public static void main(String[] args) {

        double[] notas = {70, 80, 90, 85, 95};

        double suma = 0;

        for (double nota : notas) {
            suma += nota;
        }

        double promedio = suma / notas.length;

        System.out.println("Promedio: " + promedio);
    }
}
