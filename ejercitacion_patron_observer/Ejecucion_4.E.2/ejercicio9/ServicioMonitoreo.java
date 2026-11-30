package ejercicios.ejercicio9;

public class ServicioMonitoreo implements EventoObserver {
    private final String nombre;
    public ServicioMonitoreo(String nombre) { this.nombre = nombre; }
    @Override public void recibir(EventoServidor evento) {
        System.out.println(nombre + " procesa alerta " + evento.getCategoria() +
                " | severidad " + evento.getSeveridad() + " | " + evento.getCuerpo());
    }
}
