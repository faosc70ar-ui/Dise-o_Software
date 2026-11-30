package ejercicios.ejercicio10;

public class AnalisisLegal implements RiesgoObserver {
    @Override public String getNombre() { return "Análisis legal"; }
    @Override public void actualizar(Cuenta cuenta, NivelRiesgo anterior, NivelRiesgo nuevo) {
        System.out.println(getNombre() + ": evaluando cambio de " + anterior + " a " + nuevo + ".");
    }
}
