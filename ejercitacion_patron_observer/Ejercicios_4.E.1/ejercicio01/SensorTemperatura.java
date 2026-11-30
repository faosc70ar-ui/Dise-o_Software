package observer.ejercicio01;

import java.util.ArrayList;

public class SensorTemperatura {
    private ArrayList<Observador> observadores = new ArrayList<Observador>();
    private double temperatura;

    public void agregarObservador(Observador observador) {
        observadores.add(observador);
    }

    public void eliminarObservador(Observador observador) {
        observadores.remove(observador);
    }

    public void cambiarTemperatura(double nuevaTemperatura) {
        temperatura = nuevaTemperatura;
        System.out.println("\nEl sensor registra: " + temperatura + " grados.");
        for (Observador observador : observadores) {
            observador.actualizar(temperatura);
        }
    }
}
