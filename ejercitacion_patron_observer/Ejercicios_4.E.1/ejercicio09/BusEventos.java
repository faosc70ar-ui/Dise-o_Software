package observer.ejercicio09;

import java.util.ArrayList;
import java.util.HashMap;

public class BusEventos {
    private HashMap<String, ArrayList<ObservadorEvento>> suscriptores =
            new HashMap<String, ArrayList<ObservadorEvento>>();

    public synchronized void suscribir(String tipo, ObservadorEvento observador) {
        if (!suscriptores.containsKey(tipo)) {
            suscriptores.put(tipo, new ArrayList<ObservadorEvento>());
        }
        suscriptores.get(tipo).add(observador);
    }

    public synchronized void cancelarSuscripcion(
            String tipo, ObservadorEvento observador) {
        if (suscriptores.containsKey(tipo)) {
            suscriptores.get(tipo).remove(observador);
        }
    }

    public void publicar(Evento evento) {
        ArrayList<ObservadorEvento> copia;

        synchronized (this) {
            ArrayList<ObservadorEvento> lista = suscriptores.get(evento.getTipo());
            if (lista == null) {
                System.out.println("No hay suscriptores para " + evento.getTipo());
                return;
            }
            copia = new ArrayList<ObservadorEvento>(lista);
        }

        for (ObservadorEvento observador : copia) {
            try {
                observador.recibirEvento(evento);
            } catch (Exception e) {
                System.out.println("Un observador fallo: " + e.getMessage());
            }
        }
    }
}
