package Ejercicio16;

public class Producto {

    protected String nombre;

    public Producto(String nombre) {
        this.nombre = nombre;
    }

    public void mostrarTipo() {
        System.out.println("Producto: " + nombre);
    }
}
