package Ejercicio03;

public class PagoTarjeta extends Pago {

    @Override
    public void procesarPago() {
        System.out.println("Pago realizado con tarjeta.");
    }
}
