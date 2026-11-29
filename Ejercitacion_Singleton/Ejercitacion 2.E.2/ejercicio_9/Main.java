package ejercicio_9;

public class Main {
    public static void main(String[] args) {
        GestorImpresion gestor = GestorImpresion.getInstancia();
        Thread[] hilos = new Thread[10];

        // Cada hilo representa un sector que envía tres documentos.
        for (int i = 0; i < hilos.length; i++) {
            final int numeroHilo = i + 1;
            hilos[i] = new Thread(() -> {
                for (int j = 1; j <= 3; j++) {
                    String id = "DOC-" + numeroHilo + "-" + j;
                    String sector = "Sector-" + numeroHilo;
                    gestor.encolarDocumento(new DocumentoImpresion(
                            id, "Archivo-" + id + ".pdf", sector, 2 + j));
                }
            });
        }

        for (int i = 0; i < hilos.length; i++) {
            hilos[i].start();
        }

        // No empezamos a procesar hasta que los diez hilos terminen de enviar.
        for (int i = 0; i < hilos.length; i++) {
            try {
                hilos[i].join();
            } catch (InterruptedException e) {
                System.out.println("Se interrumpio la ejecucion");
                Thread.currentThread().interrupt();
                return;
            }
        }

        gestor.procesarDocumentos();
        gestor.mostrarInforme();
        System.out.println("\nTotal esperado: 30 | Total procesado: " + gestor.getCantidadProcesados());
    }
}
