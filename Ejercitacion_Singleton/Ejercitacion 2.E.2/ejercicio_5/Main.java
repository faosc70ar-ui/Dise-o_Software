package ejercicio_5;

public class Main {
    public static void main(String[] args) {
        GestorReservas gestor = GestorReservas.getInstancia();
        Thread[] hilos = new Thread[30];

        // Simulamos treinta puestos intentando reservar al mismo tiempo.
        for (int i = 0; i < hilos.length; i++) {
            final int numeroSocio = i + 1;
            hilos[i] = new Thread(() -> {
                gestor.reservar("Socio-" + numeroSocio);
            });
        }

        for (int i = 0; i < hilos.length; i++) {
            hilos[i].start();
        }

        // Esperamos a que todas las solicitudes terminen.
        for (int i = 0; i < hilos.length; i++) {
            try {
                hilos[i].join();
            } catch (InterruptedException e) {
                System.out.println("Se interrumpio la ejecucion");
                Thread.currentThread().interrupt();
                return;
            }
        }

        gestor.mostrarEstado();

        // Prueba de cancelacion: libera un lugar si la reserva existe.
        gestor.cancelarReserva("Socio-1");
        gestor.mostrarEstado();
    }
}
