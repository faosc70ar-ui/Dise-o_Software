package ejercicios.ejercicio9;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BusEventos {
    private final Map<CategoriaAlerta, List<EventoObserver>> observadores = new EnumMap<>(CategoriaAlerta.class);
    private final ExecutorService ejecutor = Executors.newFixedThreadPool(3);

    public BusEventos() {
        for (CategoriaAlerta categoria : CategoriaAlerta.values()) observadores.put(categoria, new ArrayList<>());
    }
    public synchronized void suscribir(CategoriaAlerta categoria, EventoObserver observer) {
        observadores.get(categoria).add(observer);
    }
    public synchronized void cancelar(CategoriaAlerta categoria, EventoObserver observer) {
        observadores.get(categoria).remove(observer);
    }
    public void publicar(EventoServidor evento) {
        List<EventoObserver> copia;
        synchronized (this) { copia = new ArrayList<>(observadores.get(evento.getCategoria())); }
        for (EventoObserver observer : copia) {
            ejecutor.submit(() -> {
                try { observer.recibir(evento); }
                catch (Exception e) { System.out.println("Error aislado en observador: " + e.getMessage()); }
            });
        }
    }
    public void cerrar() {
        ejecutor.shutdown();
    }
}
