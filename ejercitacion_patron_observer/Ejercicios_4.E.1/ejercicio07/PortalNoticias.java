package observer.ejercicio07;

import java.util.ArrayList;
import java.util.HashMap;

public class PortalNoticias {
    private HashMap<String, ArrayList<ObservadorNoticias>> suscriptores =
            new HashMap<String, ArrayList<ObservadorNoticias>>();

    public void suscribir(String categoria, ObservadorNoticias lector) {
        if (!suscriptores.containsKey(categoria)) {
            suscriptores.put(categoria, new ArrayList<ObservadorNoticias>());
        }
        suscriptores.get(categoria).add(lector);
    }

    public void cancelarSuscripcion(String categoria, ObservadorNoticias lector) {
        if (suscriptores.containsKey(categoria)) {
            suscriptores.get(categoria).remove(lector);
        }
    }

    public void publicar(Noticia noticia) {
        System.out.println("\nNueva noticia publicada: " + noticia.getTitulo());
        ArrayList<ObservadorNoticias> lectores =
                suscriptores.get(noticia.getCategoria());

        if (lectores != null) {
            for (ObservadorNoticias lector : lectores) {
                lector.recibirNoticia(noticia);
            }
        } else {
            System.out.println("No hay lectores suscritos a esta categoria.");
        }
    }
}
