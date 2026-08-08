package Ejercicio02;

public class Vehiculo {
    private String marca;

    public Vehiculo(String marca) {
        this.marca = marca;
    }

    public String getMarca() {
        return marca;
    }

    public void mostrarDatos() {
        System.out.println("Marca: " + marca);
    }
}
