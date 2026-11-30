package observer.ejercicio02;

import java.util.ArrayList;

public class Reproductor {
    private ArrayList<ObservadorReproductor> observadores =
            new ArrayList<ObservadorReproductor>();
    private String cancionActual = "Ninguna";
    private String estado = "Detenido";

    public void suscribir(ObservadorReproductor observador) {
        observadores.add(observador);
    }

    public void cancelarSuscripcion(ObservadorReproductor observador) {
        observadores.remove(observador);
    }

    public void cambiarCancion(String cancion) {
        cancionActual = cancion;
        notificar();
    }

    public void cambiarEstado(String nuevoEstado) {
        estado = nuevoEstado;
        notificar();
    }

    private void notificar() {
        for (ObservadorReproductor observador : observadores) {
            observador.actualizar(cancionActual, estado);
        }
    }
}
