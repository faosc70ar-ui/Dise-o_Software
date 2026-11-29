package ejercicio_10;

public class Main {
    public static void main(String[] args) {
        AdministradorTurnos recepcion = AdministradorTurnos.getInstancia();
        AdministradorTurnos autoservicio = AdministradorTurnos.getInstancia();

        // Se carga un único horario para un profesional y una fecha.
        recepcion.agregarHorario("Dra. Gomez", "25/11/2026", "10:00");

        // Veinte hilos intentan reservar exactamente el mismo horario.
        Thread[] hilos = new Thread[20];

        for (int i = 0; i < hilos.length; i++) {
            final int numeroPaciente = i + 1;
            hilos[i] = new Thread(() -> {
                autoservicio.reservarTurno("Paciente-" + numeroPaciente,
                        "Dra. Gomez", "25/11/2026", "10:00");
            });
        }

        for (int i = 0; i < hilos.length; i++) {
            hilos[i].start();
        }

        for (int i = 0; i < hilos.length; i++) {
            try {
                hilos[i].join();
            } catch (InterruptedException e) {
                System.out.println("Se interrumpio la ejecucion");
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println("\nAgenda vista desde recepcion:");
        recepcion.mostrarAgenda();
        System.out.println("\n¿Recepcion y autoservicio comparten administrador? "
                + (recepcion == autoservicio));

        // La cancelacion libera el horario para una nueva reserva.
        recepcion.cancelarTurno("Dra. Gomez", "25/11/2026", "10:00");
        recepcion.reservarTurno("Paciente-Nuevo", "Dra. Gomez", "25/11/2026", "10:00");
        autoservicio.mostrarAgenda();
    }
}
