package observer.ejercicio07;

public class Main {
    public static void main(String[] args) {
        PortalNoticias portal = new PortalNoticias();

        Lector ana = new Lector("Ana");
        Lector juan = new Lector("Juan");
        Lector pedro = new Lector("Pedro");

        portal.suscribir("Tecnologia", ana);
        portal.suscribir("Deportes", juan);
        portal.suscribir("Tecnologia", pedro);

        portal.publicar(new Noticia("Tecnologia", "Nuevo avance en inteligencia artificial"));
        portal.publicar(new Noticia("Deportes", "Resultados de la final"));
    }
}
