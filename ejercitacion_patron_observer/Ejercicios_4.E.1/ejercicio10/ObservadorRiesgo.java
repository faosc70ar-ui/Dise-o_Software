package observer.ejercicio10;

public interface ObservadorRiesgo {
    String getNombre();
    void procesar(String cliente, String nivelRiesgo) throws Exception;
}
