package ejercicio_8;

// Separa el uso del compresor de la decisión sobre qué compresor crear.
public class ServicioCompresion {
    public void comprimirArchivo(CreadorCompresor creador, String archivo) {
        if (creador == null) {
            throw new IllegalArgumentException("El creador no puede ser null.");
        }

        if (archivo == null || archivo.isBlank()) {
            throw new IllegalArgumentException("El nombre del archivo es obligatorio.");
        }

        Compresor compresor = creador.crearCompresor();
        compresor.comprimir(archivo);
    }
}
