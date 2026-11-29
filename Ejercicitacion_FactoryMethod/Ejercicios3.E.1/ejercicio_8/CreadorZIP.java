package ejercicio_8;

public class CreadorZIP extends CreadorCompresor {
    @Override
    public Compresor crearCompresor() {
        return new CompresorZIP();
    }
}
