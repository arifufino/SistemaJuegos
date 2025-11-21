package Tareas.SistemaJuegos;

public class CarreraVehiculos extends Juegos {
    private int numeroJuagorsMax;

    public CarreraVehiculos (String nombre, String desarrollador, int añoLanzamiento, int numeroJuagorsMax){
        super(nombre, desarrollador, añoLanzamiento);
        this.numeroJuagorsMax=numeroJuagorsMax;
    }
    @Override
    public void mostrarDetalles() {
        System.out.println("\nJuego: " + nombre );
        System.out.println("Desarrollador: " + desarrollador);
        System.out.println("Año: " + añoLanzamiento);
        System.out.println("Jugadores máximo: " + numeroJuagorsMax);

    }

}
