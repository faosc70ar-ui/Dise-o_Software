package ejercicios.ejercicio3;

import java.util.ArrayList;
import java.util.List;

public class Juego {
    private int puntuacion;
    private final List<PuntuacionObserver> observadores = new ArrayList<>();

    public void agregarObservador(PuntuacionObserver o) { observadores.add(o); }
    public void quitarObservador(PuntuacionObserver o) { observadores.remove(o); }

    public void sumarPuntos(int puntos) {
        if (puntos <= 0) return;
        puntuacion += puntos;
        for (PuntuacionObserver o : new ArrayList<>(observadores)) {
            o.actualizarPuntuacion(puntuacion);
        }
    }
}
