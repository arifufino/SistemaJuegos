package Tareas.SistemaJuegos;

public abstract class Juegos {
    protected String nombre;
    protected String desarrollador;
    protected int añoLanzamiento;

    public Juegos (String nombre, String desarrollador, int añoLanzamiento){
        this.nombre=nombre;
        this.desarrollador=desarrollador;
        this.añoLanzamiento=añoLanzamiento;
    }

    public abstract void mostrarDetalles();

    public String getNombre(){
        return nombre;
    }

    public String getDesarrollador(){
        return desarrollador;
    }
    public int getAñoLanzamiento(){
        return añoLanzamiento;
    }

    public String getTipo() {
        return getClass().getSimpleName();
    }
}

