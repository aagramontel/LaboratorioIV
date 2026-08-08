package Ejercicio16;

public class Main {
    public static void main(String[] args) {

        Producto p1 = new ProductoFisico("Laptop");
        Producto p2 = new ProductoDigital("Curso de desarrollo web");

        p1.mostrarTipo();
        p2.mostrarTipo();
    }
}
