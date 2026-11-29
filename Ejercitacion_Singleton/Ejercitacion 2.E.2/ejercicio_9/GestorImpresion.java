package ejercicio_9;

import java.util.HashSet;
import java.util.LinkedList;

public class GestorImpresion {
    private static GestorImpresion instancia;
    private LinkedList<DocumentoImpresion> cola;
    private LinkedList<DocumentoImpresion> procesados;
    private HashSet<String> identificadores;

    private GestorImpresion() {
        cola = new LinkedList<>();
        procesados = new LinkedList<>();
        identificadores = new HashSet<>();
    }

    // Protege la inicializacion para que dos hilos no creen dos instancias.
    public static synchronized GestorImpresion getInstancia() {
        if (instancia == null) {
            instancia = new GestorImpresion();
        }
        return instancia;
    }

    // Todos los hilos comparten la misma cola y entran de a uno a este metodo.
    public synchronized void encolarDocumento(DocumentoImpresion documento) {
        if (documento == null || documento.getId() == null || documento.getId().isBlank()
                || documento.getNombre() == null || documento.getNombre().isBlank()
                || documento.getSector() == null || documento.getSector().isBlank()
                || documento.getPaginas() <= 0) {
            System.out.println("Documento invalido");
            return;
        }

        if (!identificadores.add(documento.getId())) {
            System.out.println("ID repetido: " + documento.getId());
            return;
        }

        cola.add(documento);
        System.out.println("Documento encolado: " + documento.getId());
    }

    public synchronized void procesarDocumentos() {
        while (!cola.isEmpty()) {
            DocumentoImpresion documento = cola.poll();
            System.out.println("Imprimiendo: " + documento.getNombre());
            procesados.add(documento);
        }
    }

    public synchronized void mostrarInforme() {
        System.out.println("\nInforme de trabajos procesados: " + procesados.size());
        for (DocumentoImpresion documento : procesados) {
            documento.mostrarDatos();
        }
    }

    public synchronized int getCantidadProcesados() {
        return procesados.size();
    }
}
