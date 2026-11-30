package observer.ejercicio09;

public class Evento {
    private String tipo;
    private String datos;

    public Evento(String tipo, String datos) {
        this.tipo = tipo;
        this.datos = datos;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDatos() {
        return datos;
    }
}
