package ejercicio_3;

import java.util.LinkedList;

public class Catalogo {
    private static Catalogo instancia;
    private LinkedList<Libro> libros;

    private Catalogo() {
        libros = new LinkedList<>();
    }

    public static Catalogo getInstancia() {
        if (instancia == null) {
            instancia = new Catalogo();
        }
        return instancia;
    }

    public void agregarLibro(Libro libro) {
        if (libro == null || libro.getCodigo() == null || libro.getCodigo().isBlank()
                || libro.getTitulo() == null || libro.getTitulo().isBlank()
                || libro.getEjemplares() < 0) {
            System.out.println("Los datos del libro son invalidos");
            return;
        }

        for (Libro existente : libros) {
            if (existente.getCodigo().equalsIgnoreCase(libro.getCodigo())) {
                System.out.println("Ya existe un libro con ese codigo");
                return;
            }
        }

        libros.add(libro);
        System.out.println("Libro agregado correctamente");
    }

    public void buscarPorTitulo(String titulo) {
        boolean encontrado = false;
        for (Libro libro : libros) {
            if (libro.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                libro.mostrarDatos();
                encontrado = true;
            }
        }
        if (!encontrado) System.out.println("No se encontraron libros con ese titulo");
    }

    public void buscarPorAutor(String autor) {
        boolean encontrado = false;
        for (Libro libro : libros) {
            if (libro.getAutor().toLowerCase().contains(autor.toLowerCase())) {
                libro.mostrarDatos();
                encontrado = true;
            }
        }
        if (!encontrado) System.out.println("No se encontraron libros de ese autor");
    }

    public void actualizarEjemplares(String codigo, int cantidad) {
        if (cantidad < 0) {
            System.out.println("La cantidad no puede ser negativa");
            return;
        }

        for (Libro libro : libros) {
            if (libro.getCodigo().equalsIgnoreCase(codigo)) {
                libro.setEjemplares(cantidad);
                System.out.println("Cantidad actualizada");
                return;
            }
        }
        System.out.println("No existe un libro con ese codigo");
    }

    public void mostrarCatalogo() {
        if (libros.isEmpty()) {
            System.out.println("El catalogo esta vacio");
            return;
        }
        for (Libro libro : libros) libro.mostrarDatos();
    }
}
