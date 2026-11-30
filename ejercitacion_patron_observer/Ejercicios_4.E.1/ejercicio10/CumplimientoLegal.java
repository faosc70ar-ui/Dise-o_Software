package observer.ejercicio10;

public class CumplimientoLegal implements ObservadorRiesgo {
    public String getNombre() {
        return "Cumplimiento legal";
    }

    public void procesar(String cliente, String nivelRiesgo) {
        System.out.println("Cumplimiento legal revisa a " + cliente
                + " con riesgo " + nivelRiesgo);
    }
}
