package Tareas.SistemaJuegos;

public class MarioBros extends Juegos{
    private int numeroNiveles;

    public MarioBros (String nombre, String desarrollador, int añoLanzamiento, int numeroNiveles){
        super(nombre, desarrollador, añoLanzamiento);
        this.numeroNiveles=numeroNiveles;
    }

    @Override
    public void mostrarDetalles(){
        System.out.println("\nJuego: "+ nombre);
        System.out.println("Desarollador: "+ desarrollador);
        System.out.println("Año: "+ añoLanzamiento);
        System.out.println("Numero de niveles: "+ numeroNiveles);
    }

}