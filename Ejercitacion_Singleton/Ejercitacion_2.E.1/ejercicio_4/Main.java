package ejercicio_4;

public class Main {
    static void main() {
        CacheGerente cache1 = CacheGerente.getInstancia();
        CacheGerente cache2 = CacheGerente.getInstancia();

        cache1.guardar("usuario1", "Axel");
        System.out.println(cache2.obtener("usuario1"));
        System.out.println("______________________________");
        cache1.verificarExistencia("usuario1");
        System.out.println("______________________________");
        cache2.actualizar("usuario1", "Axel Farias");
        System.out.println(cache1.obtener("Usuario1"));
        System.out.println("______________________________");
        cache1.eliminar("usuario1");
    }
}
