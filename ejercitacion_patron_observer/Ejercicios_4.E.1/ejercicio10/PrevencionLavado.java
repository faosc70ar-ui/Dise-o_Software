package observer.ejercicio10;

public class PrevencionLavado implements ObservadorRiesgo {
    public String getNombre() {
        return "Prevencion de lavado";
    }

    public void procesar(String cliente, String nivelRiesgo) throws Exception {
        if (nivelRiesgo.equalsIgnoreCase("ALTO")) {
            throw new Exception("Se requiere revision manual.");
        }
        System.out.println("Prevencion de lavado revisa a " + cliente);
    }
}
