package observer.ejercicio02;

public class Main {
    public static void main(String[] args) {
        Reproductor reproductor = new Reproductor();

        reproductor.suscribir(new VistaReproductor("Barra inferior"));
        reproductor.suscribir(new VistaReproductor("Ventana flotante"));
        reproductor.suscribir(new VistaReproductor("Widget principal"));

        reproductor.cambiarCancion("De musica ligera");
        reproductor.cambiarEstado("Reproduciendo");
        reproductor.cambiarEstado("Pausado");
    }
}
