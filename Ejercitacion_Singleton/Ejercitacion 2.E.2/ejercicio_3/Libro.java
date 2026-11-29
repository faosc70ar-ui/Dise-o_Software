package ejercicio_3;

public class Libro {
    private String codigo;
    private String titulo;
    private String autor;
    private int ejemplares;

    public Libro(String codigo, String titulo, String autor, int ejemplares) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.ejemplares = ejemplares;
    }

    public String getCodigo() { return codigo; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getEjemplares() { return ejemplares; }

    public void setEjemplares(int ejemplares) {
        if (ejemplares >= 0) {
            this.ejemplares = ejemplares;
        } else {
            System.out.println("La cantidad de ejemplares no puede ser negativa");
        }
    }

    public void mostrarDatos() {
        System.out.println("Codigo: " + codigo + " | Titulo: " + titulo
                + " | Autor: " + autor + " | Ejemplares: " + ejemplares);
    }
}
