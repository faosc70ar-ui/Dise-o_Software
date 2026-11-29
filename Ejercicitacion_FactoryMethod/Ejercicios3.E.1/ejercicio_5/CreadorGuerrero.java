package ejercicio_5;

public class CreadorGuerrero extends CreadorPersonaje {
    @Override
    public Personaje crearPersonaje() {
        return new Guerrero();
    }
}
