package ejercicios.ejercicio10;

public class SubsistemaAML implements RiesgoObserver {
    @Override public String getNombre() { return "Prevención de lavado de dinero"; }
    @Override public void actualizar(Cuenta cuenta, NivelRiesgo anterior, NivelRiesgo nuevo) {
        System.out.println(getNombre() + ": revisando cuenta " + cuenta.getIdentificador() + " (" + nuevo + ").");
    }
}
