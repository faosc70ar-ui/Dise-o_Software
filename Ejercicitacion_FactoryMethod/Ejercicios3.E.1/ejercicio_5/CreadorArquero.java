package ejercicio_5;

public class CreadorArquero extends CreadorPersonaje {
    @Override
    public Personaje crearPersonaje() {
        return new Arquero();
    }
}
