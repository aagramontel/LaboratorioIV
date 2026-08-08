package Ejercicio02;

public class Moto extends Vehiculo {
    public Moto(String marca) {
        super(marca);
    }

    @Override
    public void mostrarDatos() {
        System.out.println("Moto marca: " + getMarca());
    }
}
