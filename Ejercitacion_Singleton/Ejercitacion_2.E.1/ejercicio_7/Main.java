
package ejercicio_7;

public class Main {

    public static void main(String[] args) {

        ColaImpresion impresora = ColaImpresion.getInstancia();

        // Terminal 1
        Thread hilo1 = new Thread(() -> {
            impresora.encolarDocumento(
                    new Documento("informe.pdf", "Axel")
            );
        });

        // Terminal 2
        Thread hilo2 = new Thread(() -> {
            impresora.encolarDocumento(
                    new Documento("factura.pdf", "Martin")
            );
        });

        // Terminal 3
        Thread hilo3 = new Thread(() -> {
            impresora.encolarDocumento(
                    new Documento("trabajo.docx", "Sofia")
            );
        });

        // Iniciamos los tres hilos
        hilo1.start();
        hilo2.start();
        hilo3.start();

        // Esperamos a que terminen de encolar
        try {
            hilo1.join();
            hilo2.join();
            hilo3.join();

        } catch (InterruptedException e) {
            System.out.println("Se interrumpio la ejecucion");
            Thread.currentThread().interrupt();
        }

        // Procesamos todos los documentos
        impresora.procesarDocumento();
    }
}