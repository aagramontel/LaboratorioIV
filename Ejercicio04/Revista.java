package Ejercicio04;

public class Revista extends Material {

    public Revista(String titulo) {
        super(titulo);
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Revista: " + titulo);
    }
}
