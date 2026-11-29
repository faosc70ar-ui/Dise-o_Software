package ejercicio_5;

public class Main {
    public static void main(String[] args) {
        CreadorPersonaje creador = new CreadorGuerrero();
        creador.presentarPersonaje();

        creador = new CreadorMago();
        creador.presentarPersonaje();

        creador = new CreadorArquero();
        creador.presentarPersonaje();
    }
}
