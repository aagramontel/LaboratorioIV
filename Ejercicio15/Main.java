package Ejercicio15;

public class Main {
    public static void main(String[] args) {

        Empleado e1 = new EmpleadoTiempoCompleto("Sophia", 5000);
        Empleado e2 = new EmpleadoPorHoras("Gabriel", 40, 25);

        System.out.println("Pago empleado 1: " + e1.calcularPago());
        System.out.println("Pago empleado 2: " + e2.calcularPago());
    }
}
