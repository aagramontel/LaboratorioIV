package Ejercicio03;

public class PagoEfectivo extends Pago {

    @Override
    public void procesarPago() {
        System.out.println("Pago realizado en efectivo.");
    }
}
