package Ejercicio16;

public class ProductoDigital extends Producto {

    public ProductoDigital(String nombre) {
        super(nombre);
    }

    @Override
    public void mostrarTipo() {
        System.out.println("Producto digital: " + nombre);
    }
}
