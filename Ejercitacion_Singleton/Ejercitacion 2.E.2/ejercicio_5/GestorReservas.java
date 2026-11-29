package ejercicio_5;

import java.util.HashSet;

public class GestorReservas {
    private static GestorReservas instancia;
    private HashSet<String> reservas;
    private int capacidad;

    private GestorReservas() {
        capacidad = 10;
        reservas = new HashSet<>();
    }

    // El metodo static sincronizado protege la creacion de la instancia.
    public static synchronized GestorReservas getInstancia() {
        if (instancia == null) {
            instancia = new GestorReservas();
        }
        return instancia;
    }

    // La comprobacion y el alta se realizan juntas, sin permitir que otro hilo se interponga.
    public synchronized void reservar(String socio) {
        if (socio == null || socio.isBlank()) {
            System.out.println("Identificador de socio invalido");
            return;
        }

        if (reservas.contains(socio)) {
            System.out.println(socio + ": ya tiene una reserva");
            return;
        }

        if (reservas.size() >= capacidad) {
            System.out.println(socio + ": no quedan lugares disponibles");
            return;
        }

        reservas.add(socio);
        System.out.println(socio + ": reserva confirmada");
    }

    public synchronized void cancelarReserva(String socio) {
        if (reservas.remove(socio)) {
            System.out.println("Reserva cancelada para " + socio);
        } else {
            System.out.println("No existe una reserva para " + socio);
        }
    }

    public synchronized void mostrarEstado() {
        System.out.println("\nReservas activas: " + reservas.size());
        System.out.println("Lugares disponibles: " + (capacidad - reservas.size()));
        System.out.println("Socios: " + reservas);
    }

    public synchronized int getCantidadReservas() {
        return reservas.size();
    }

    public synchronized int getLugaresDisponibles() {
        return capacidad - reservas.size();
    }
}
