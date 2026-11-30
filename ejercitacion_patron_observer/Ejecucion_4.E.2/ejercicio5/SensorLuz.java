package ejercicios.ejercicio5;

import java.util.ArrayList;
import java.util.List;

public class SensorLuz {
    private final List<LuzObserver> observadores = new ArrayList<>();
    public void agregarObservador(LuzObserver o) { observadores.add(o); }
    public void quitarObservador(LuzObserver o) { observadores.remove(o); }
    public void medir(double intensidad) {
        if (intensidad < 0 || intensidad > 100) throw new IllegalArgumentException("La intensidad debe estar entre 0 y 100");
        System.out.println("Sensor: intensidad exterior = " + intensidad);
        for (LuzObserver o : new ArrayList<>(observadores)) o.actualizar(intensidad);
    }
}
