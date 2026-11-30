package ejercicios.ejercicio9;

public class EventoServidor {
    private final CategoriaAlerta categoria;
    private final int severidad;
    private final String cuerpo;
    public EventoServidor(CategoriaAlerta categoria, int severidad, String cuerpo) {
        this.categoria = categoria; this.severidad = severidad; this.cuerpo = cuerpo;
    }
    public CategoriaAlerta getCategoria() { return categoria; }
    public int getSeveridad() { return severidad; }
    public String getCuerpo() { return cuerpo; }
}
