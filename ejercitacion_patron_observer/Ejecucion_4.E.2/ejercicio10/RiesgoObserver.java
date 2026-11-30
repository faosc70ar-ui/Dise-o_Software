package ejercicios.ejercicio10;

public interface RiesgoObserver {
    String getNombre();
    void actualizar(Cuenta cuenta, NivelRiesgo nivelAnterior, NivelRiesgo nivelNuevo) throws Exception;
}
