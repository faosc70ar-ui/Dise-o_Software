package ejercicios.ejercicio7;

public class Usuario implements CanalObserver {
    private final String nombre;
    public Usuario(String nombre) { this.nombre = nombre; }
    @Override public void nuevoVideo(Video video) {
        System.out.println(nombre + " recibió una alerta: " + video.getCanal() + " publicó " + video.getTitulo());
    }
}
