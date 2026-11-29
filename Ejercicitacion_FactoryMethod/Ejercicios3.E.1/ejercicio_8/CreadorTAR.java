package ejercicio_8;

public class CreadorTAR extends CreadorCompresor {
    @Override
    public Compresor crearCompresor() {
        return new CompresorTAR();
    }
}
