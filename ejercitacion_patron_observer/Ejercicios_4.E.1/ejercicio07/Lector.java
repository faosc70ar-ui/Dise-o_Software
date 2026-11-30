package observer.ejercicio07;

public class Lector implements ObservadorNoticias {
    private String nombre;

    public Lector(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void recibirNoticia(Noticia noticia) {
        System.out.println(nombre + " recibe: [" + noticia.getCategoria()
                + "] " + noticia.getTitulo());
    }
}
