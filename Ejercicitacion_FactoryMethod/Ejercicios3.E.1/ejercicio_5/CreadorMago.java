package ejercicio_5;

public class CreadorMago extends CreadorPersonaje {
    @Override
    public Personaje crearPersonaje() {
        return new Mago();
    }
}
