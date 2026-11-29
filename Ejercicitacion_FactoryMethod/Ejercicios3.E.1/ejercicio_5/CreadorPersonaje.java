package ejercicio_5;

public abstract class CreadorPersonaje {
    public abstract Personaje crearPersonaje();

    public void presentarPersonaje() {
        Personaje personaje = crearPersonaje();
        personaje.mostrarInformacion();
    }
}
