package Ejercicio02;

public class Carro extends Vehiculo {
    public Carro(String marca) {
        super(marca);
    }

    @Override
    public void mostrarDatos() {
        System.out.println("Carro marca: " + getMarca());
    }
}
