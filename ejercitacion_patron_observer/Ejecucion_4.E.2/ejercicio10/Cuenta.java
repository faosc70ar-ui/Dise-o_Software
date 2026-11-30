package ejercicios.ejercicio10;

public class Cuenta {
    private final String identificador;
    private NivelRiesgo nivelRiesgo;
    public Cuenta(String identificador, NivelRiesgo nivelInicial) {
        this.identificador = identificador; this.nivelRiesgo = nivelInicial;
    }
    public String getIdentificador() { return identificador; }
    public synchronized NivelRiesgo getNivelRiesgo() { return nivelRiesgo; }
    public synchronized void setNivelRiesgo(NivelRiesgo nivel) { nivelRiesgo = nivel; }
}
