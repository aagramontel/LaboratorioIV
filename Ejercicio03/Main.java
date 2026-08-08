package Ejercicio03;

public class Main {
    public static void main(String[] args) {

        Pago p1 = new PagoTarjeta();
        Pago p2 = new PagoEfectivo();

        p1.procesarPago();
        p2.procesarPago();
    }
}