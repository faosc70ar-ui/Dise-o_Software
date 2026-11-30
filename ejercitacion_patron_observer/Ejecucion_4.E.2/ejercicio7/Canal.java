package ejercicios.ejercicio7;

import java.util.ArrayList;
import java.util.List;

public class Canal {
    private final String nombre;
    private final List<CanalObserver> suscriptores = new ArrayList<>();
    public Canal(String nombre) { this.nombre = nombre; }
    public void suscribir(CanalObserver usuario) { if (!suscriptores.contains(usuario)) suscriptores.add(usuario); }
    public void cancelarSuscripcion(CanalObserver usuario) { suscriptores.remove(usuario); }
    public void publicarVideo(String titulo) {
        Video video = new Video(titulo, nombre);
        for (CanalObserver usuario : new ArrayList<>(suscriptores)) usuario.nuevoVideo(video);
    }
}
