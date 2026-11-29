package ejercicio_7;

public class CreadorMovil extends CreadorInterfaz {
    @Override
    public InterfazGrafica crearInterfaz() {
        return new InterfazMovilMinimalista();
    }
}
