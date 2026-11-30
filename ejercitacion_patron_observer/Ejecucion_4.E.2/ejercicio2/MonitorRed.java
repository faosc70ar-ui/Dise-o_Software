package ejercicios.ejercicio2;

import java.util.ArrayList;
import java.util.List;

public class MonitorRed {
    private final List<RedObserver> observadores = new ArrayList<>();
    private EstadoRed estado = EstadoRed.DESCONECTADO;

    public synchronized void agregarObservador(RedObserver o) { observadores.add(o); }
    public synchronized void quitarObservador(RedObserver o) { observadores.remove(o); }

    public void cambiarEstado(EstadoRed nuevoEstado) {
        List<RedObserver> copia;
        synchronized (this) {
            if (estado == nuevoEstado) return;
            estado = nuevoEstado;
            copia = new ArrayList<>(observadores);
        }
        for (RedObserver o : copia) o.actualizar(nuevoEstado);
    }
}
