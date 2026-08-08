package Ejercicio16;

public class ProductoFisico extends Producto {

    public ProductoFisico(String nombre) {
        super(nombre);
    }

    @Override
    public void mostrarTipo() {
        System.out.println("Producto físico: " + nombre);
    }
}
