package ejercicio_7;

public class CreadorEscritorio extends CreadorInterfaz {
    @Override
    public InterfazGrafica crearInterfaz() {
        return new InterfazEscritorioOscura();
    }
}
