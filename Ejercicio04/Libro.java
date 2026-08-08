package Ejercicio04;

public class Libro extends Material {

    public Libro(String titulo) {
        super(titulo);
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Título: " + titulo);
    }
    
}
