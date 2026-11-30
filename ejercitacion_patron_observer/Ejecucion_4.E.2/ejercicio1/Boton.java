package ejercicios.ejercicio1;

import java.util.ArrayList;
import java.util.List;

public class Boton {
    private final List<ClickListener> observadores = new ArrayList<>();

    public void agregarObservador(ClickListener observador) {
        observadores.add(observador);
    }

    public void quitarObservador(ClickListener observador) {
        observadores.remove(observador);
    }

    public void hacerClic() {
        System.out.println("Botón presionado.");
        for (ClickListener observador : new ArrayList<>(observadores)) {
            observador.alHacerClic();
        }
    }
}
