package observer.ejercicio08;

import java.util.ArrayList;

public class Tarea {
    private String nombre;
    private String estado;
    private ArrayList<ObservadorTarea> observadores =
            new ArrayList<ObservadorTarea>();

    public Tarea(String nombre) {
        this.nombre = nombre;
        this.estado = "Pendiente";
    }

    public void agregarObservador(ObservadorTarea observador) {
        observadores.add(observador);
    }

    public void quitarObservador(ObservadorTarea observador) {
        observadores.remove(observador);
    }

    public void cambiarEstado(String nuevoEstado) {
        estado = nuevoEstado;
        System.out.println("La tarea cambio a: " + estado);
        for (ObservadorTarea observador : observadores) {
            observador.actualizar(nombre, estado);
        }
    }
}
