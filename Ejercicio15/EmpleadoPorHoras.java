package Ejercicio15;

public class EmpleadoPorHoras extends Empleado {

    private int horas;
    private double pagoHora;

    public EmpleadoPorHoras(String nombre, int horas, double pagoHora) {
        super(nombre);
        this.horas = horas;
        this.pagoHora = pagoHora;
    }

    @Override
    public double calcularPago() {
        return horas * pagoHora;
    }
}
